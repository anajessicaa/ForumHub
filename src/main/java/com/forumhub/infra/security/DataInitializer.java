package com.forumhub.infra.security;

import com.forumhub.domain.topic.Topico;
import com.forumhub.domain.topic.TopicoRepository;
import com.forumhub.domain.user.Usuario;
import com.forumhub.domain.user.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository userRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Criar admin se não existir
        Usuario admin = userRepository.findByEmail("admin@example.com");
        if (admin == null) {
            admin = new Usuario();
            admin.setEmail("admin@example.com");
            admin.setName("Admin User");
            admin.setPassword(passwordEncoder.encode("123456"));
            userRepository.save(admin);
            System.out.println("Admin criado: admin@example.com / 123456");
        }

        // Criar tópicos iniciais se não existirem
        if (topicoRepository.count() == 0) {
            Topico t1 = new Topico();
            t1.setTitle("Bem-vindo ao ForumHub");
            t1.setMessage("Este é o primeiro tópico de teste.");
            t1.setCourseName("Introdução");
            t1.setUserEmail(admin.getEmail());
            topicoRepository.save(t1);

            Topico t2 = new Topico();
            t2.setTitle("Dicas de estudo");
            t2.setMessage("Compartilhe aqui suas dicas de estudo.");
            t2.setCourseName("Geral");
            t2.setUserEmail(admin.getEmail());
            topicoRepository.save(t2);

            System.out.println("Tópicos iniciais criados.");
        }
    }
}
