package com.forumhub.service;

import com.forumhub.domain.topic.Topico;
import com.forumhub.domain.topic.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicRepository;

    public Topico createTopic(Topico topic, UserDetails user) {
        topic.setUserEmail(user.getUsername());
        return topicRepository.save(topic);
    }

    public List<Topico> getAllTopics() {
        return topicRepository.findAll();
    }

    public void deleteTopic(Long id) {
        topicRepository.deleteById(id);
    }

    public Topico updateTopic(Long id, Topico topic) {
        Topico existingTopic = topicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));
        existingTopic.setTitle(topic.getTitle());
        existingTopic.setMessage(topic.getMessage());
        existingTopic.setCourseName(topic.getCourseName());
        return topicRepository.save(existingTopic);
    }
}
