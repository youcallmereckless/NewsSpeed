package org.example.newspeed.controller;

import lombok.RequiredArgsConstructor;
import org.example.newspeed.dto.reponse.CommentCreateResponseDto;
import org.example.newspeed.dto.reponse.CommentReadAllResponseDto;
import org.example.newspeed.dto.reponse.CommentReadSingleResponseDto;
import org.example.newspeed.dto.reponse.CommentUpdateResponseDto;
import org.example.newspeed.dto.request.CommentCreateRequestDto;
import org.example.newspeed.dto.request.CommentUpdateRequestDto;
import org.example.newspeed.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    // 댓글 생성 기능
    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<CommentCreateResponseDto> createComment(
            @SessionAttribute(name = "LOGIN_USER") Long userId,
            @PathVariable Long postId,
            @RequestBody CommentCreateRequestDto commentRequestDto
            ) {
        return ResponseEntity.ok(commentService.createComment(userId, postId, commentRequestDto));
    }

    // 댓글 전체 조회 기능
    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommentReadAllResponseDto>> getAllComments(
            @PathVariable Long postId
    ) {
        return ResponseEntity.ok(commentService.getAllComments(postId));
    }

    // 댓글 단건 조회 기능
    @GetMapping("/posts/{postId}/comments/{commentId}")
    public ResponseEntity<CommentReadSingleResponseDto> getComment(
            @PathVariable Long postId,
            @PathVariable Long commentId
    ) {
        return ResponseEntity.ok(commentService.getComment(postId, commentId));
    }

    // 댓글 수정 기능
    @PutMapping("/posts/{postId}/comments/{commentId}")
    public ResponseEntity<CommentUpdateResponseDto> updateComment(
            @SessionAttribute(name = "LOGIN_USER") Long userId,
            @PathVariable Long postId,
            @PathVariable Long commentId,
            @RequestBody CommentUpdateRequestDto commentUpdateRequestDto
            ) {
        return ResponseEntity.ok(commentService.updateComment(userId, postId, commentId, commentUpdateRequestDto));
    }

    // 댓글 삭제 기능
    @DeleteMapping("/posts/{postId}/comments/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @SessionAttribute(name = "LOGIN_USER") Long userId,
            @PathVariable Long postId,
            @PathVariable Long commentId
    ) {
        commentService.deleteComment(userId, postId, commentId);
        return ResponseEntity.ok().build();
    }
}
