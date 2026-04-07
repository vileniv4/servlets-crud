package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepository {

    // Потокобезопасное хранилище: id → Post
    private final Map<Long, Post> posts = new ConcurrentHashMap<>();

    // Потокобезопасный счётчик для генерации ID
    private final AtomicLong nextId = new AtomicLong(0);

    public List<Post> all() {
        return new ArrayList<>(posts.values());
    }

    public Optional<Post> getById(long id) {
        return Optional.ofNullable(posts.get(id));
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            // Создание нового поста: генерируем новый ID
            long id = nextId.incrementAndGet();
            post.setId(id);
            posts.put(id, post);
        } else {
            // Обновление существующего: проверяем, есть ли такой пост
            if (!posts.containsKey(post.getId())) {
                throw new NotFoundException("Post with id=" + post.getId() + " not found");
            }
            posts.put(post.getId(), post);
        }
        return post;
    }

    public void removeById(long id) {
        posts.remove(id);
    }
}