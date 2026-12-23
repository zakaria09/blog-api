package dev.zak.blog.post;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @Valid @RequestBody CreatePostRequest request
    ) {
        // call the post service create set the post object and then save it to the repository
        Post post = postService.create(request);
        // call the dto from method to shape the response to only include the properties we want to respond with
        PostResponse createdPostDto = PostResponse.from(post);
        // finally call the response entity to respond with the created post and http status
        return new ResponseEntity<>(createdPostDto, HttpStatus.CREATED);
    }

    @GetMapping("/{slug}")
    public ResponseEntity<PostResponse> getPostById(@PathVariable String slug) {
        Post post = postService.getBySlug(slug);
        return ResponseEntity.ok(PostResponse.from(post));
    }
}
