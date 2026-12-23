package dev.zak.blog.post;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreatePostRequest(
        @NotBlank(message = ERROR_MESSAGE_TITLE_LENGTH)
        @Size(max = 255, message = ERROR_MESSAGE_TITLE_LENGTH)
        String title,
        @NotBlank
        String content
) {
    private static final String ERROR_MESSAGE_TITLE_LENGTH = "Title must be between 1 and 255 characters";
}