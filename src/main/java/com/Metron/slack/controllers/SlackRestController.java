package com.Metron.slack.controllers;

import com.Metron.slack.entities.Request;
import com.Metron.slack.services.SlackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/slack")
@RestController
public class SlackRestController {
    @Autowired
    SlackService slackService;
    @PostMapping("/command")
    public ResponseEntity<?> handleSlashCommand(Request request) {
        String result = slackService.executeQuery(request.text);
        slackService.respond(request.url, result);
        return ResponseEntity.ok().build();
    }

}
