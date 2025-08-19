package com.forumhub.controller;

import com.forumhub.domain.topic.Topico;
import com.forumhub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicoController {

    @Autowired
    private TopicoService topicService;

    @PostMapping
    public ResponseEntity<Topico> createTopic(@Valid @RequestBody Topico topic, @AuthenticationPrincipal UserDetails user) throws URISyntaxException {
        Topico createdTopic = topicService.createTopic(topic, user);
        return ResponseEntity.created(new URI("/topics/" + createdTopic.getId())).body(createdTopic);
    }

    @GetMapping
    public List<Topico> getAllTopics() {
        return topicService.getAllTopics();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTopic(@PathVariable Long id) {
        topicService.deleteTopic(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topico> updateTopic(@PathVariable Long id, @Valid @RequestBody Topico topic) {
        Topico updatedTopic = topicService.updateTopic(id, topic);
        return ResponseEntity.ok(updatedTopic);
    }
}
