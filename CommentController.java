/*
NAME:JAINABA JALLOW
        MAT NO:22616078
ROLE:COMMENT CONTROLLER
*/
package com.example.blogapi.controller;

import com.example.blogapi.dto.*;
import com.example.blogapi.service.CommentService;
import jakarta.Validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/comments")
    public ResponseEntity<List<CommentResponse>> getAll() {
        return ResponseEntity.ok(commentService.getAllComments());
    }

    @GetMapping("/comments/{id}")
        return ResponseEntity.ok(commentService.getCommentById(id));
    }

    @PostMapping("/comments")
    public ResponseEntity<CommentResponse> create(@Valid @RequestBody CommentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.createComment(request));
    }

    @PutMapping("/comments/{id}")
    public ResponseEntity<CommentResponse> update(@PathVariable Long id, @Valid @RequestBody commentRequest requst) {
        return ResponseEntity.ok(commentService.updateComment(id, request));
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/posts/{id}/comments")
    public ResponseEntity<List<CommentResponse>> getByPost(@PathVariable Long id) {
        return ResponseEntity.ok(commentService.getCommentsByPostId(id));
    }


}