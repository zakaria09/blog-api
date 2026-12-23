package dev.zak.blog.post;

import java.time.Instant;
import java.util.UUID;

public record PostResponse(
        UUID id,
        String title,
        String slug,
        String content,
        PostStatus status,
        Instant publishedAt,
        Instant createdAt
) {
    /*
    The mapper is a static method on the DTO because nothing else outside references it for now
     */
    public static PostResponse from(Post post) {
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getSlug(),
                post.getContent(),
                post.getStatus(),
                post.getPublishedAt(),
                post.getCreatedAt()
        );
    }
}