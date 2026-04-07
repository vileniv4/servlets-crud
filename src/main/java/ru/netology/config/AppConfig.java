package ru.netology.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.controller.PostController;
import ru.netology.repository.PostRepository;
import ru.netology.service.PostService;


@Configuration  // класс конфигурация Spring
public class AppConfig {

    @Bean  // Spring создаст бин из этого метода
    public PostRepository postRepository() {
        return new PostRepository();
    }

    @Bean  // Spring создаст бин и инжектирует PostRepository
    public PostService postService(PostRepository postRepository) {
        return new PostService(postRepository);
    }

    @Bean  // Spring создаст бин и инжектирует PostService
    public PostController postController(PostService postService) {
        return new PostController(postService);
    }
}