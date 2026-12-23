package dev.zak.blog.post;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(String slug) {
        super("Post not found: " + slug);
    }
}