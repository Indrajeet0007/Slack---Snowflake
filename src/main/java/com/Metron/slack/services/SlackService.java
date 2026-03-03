package com.Metron.slack.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Map;

@Service
public class SlackService {

    @Value("${snowflake.url}")
    private String url;

    @Value("${snowflake.user}")
    private String user;

    @Value("${snowflake.password}")
    private String password;
    private final WebClient webClient;
    public  static Logger log = LoggerFactory.getLogger(SlackService.class);
    public SlackService(WebClient webClient) {
        this.webClient= webClient;
    }

        public String executeQuery(String query) {
            log.info("Query : " + query);
            StringBuilder result = new StringBuilder();
            try {
                Connection conn = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = conn.prepareStatement(query);
                ResultSet rs = stmt.executeQuery();


                while (rs.next()) {
                    result.append(rs.getString(1)).append("\n");
                }

            } catch (Exception e) {
                log.error("exception occured in executeQuery :" + e);
            } finally {

            }
            return result.toString();
        }
    public String respond(String responseUrl, String result){
        log.info("responseUrl  :"+responseUrl);
        log.info("result  :"+result);
        return webClient.post()
                .uri(responseUrl)
                .bodyValue(Map.of("text", result))
                .retrieve()
                .bodyToMono(String.class)
                .block();

    }
}
