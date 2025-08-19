package org.example.newspeed.service;

import lombok.RequiredArgsConstructor;
import org.example.newspeed.domain.Comment;
import org.example.newspeed.domain.Post;
import org.example.newspeed.domain.User;
import org.example.newspeed.dto.reponse.CommentCreateResponseDto;
import org.example.newspeed.dto.reponse.CommentReadAllResponseDto;
import org.example.newspeed.dto.reponse.CommentReadSingleResponseDto;
import org.example.newspeed.dto.reponse.CommentUpdateResponseDto;
import org.example.newspeed.dto.request.CommentCreateRequestDto;
import org.example.newspeed.dto.request.CommentUpdateRequestDto;
import org.example.newspeed.repository.CommentRepository;
import org.example.newspeed.repository.PostRepository;
import org.example.newspeed.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    // 댓글 생성
    @Transactional
    public CommentCreateResponseDto createComment(Long userId, Long postId, CommentCreateRequestDto commentRequestDto) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new IllegalArgumentException("해당 사용자가 존재하지 않습니다.")
        );

        Post post = postRepository.findById(postId).orElseThrow(
                () -> new IllegalArgumentException("해당 게시물이 존재하지 않습니다.")
        );

        Comment comment = new Comment(
                commentRequestDto.getContent(),
                user,
                post
        );

        Comment savedComment = commentRepository.save(comment);

        return new CommentCreateResponseDto(
                post.getId(),
                user.getId(),
                savedComment.getId(),
                savedComment.getContent(),
                savedComment.getCreatedAt(),
                savedComment.getModifiedAt()
        );
    }

    // 댓글 전체 조회
    @Transactional(readOnly = true)
    public List<CommentReadAllResponseDto> getAllComments(Long postId) {
        List<Comment> comments = commentRepository.findByPostId(postId);

        return comments.stream().map(comment -> new CommentReadAllResponseDto(
                comment.getPost().getId(),
                comment.getUser().getId(),
                comment.getId(),
                comment.getCreatedAt(),
                comment.getModifiedAt()
        )).collect(Collectors.toList());
    }

    // 댓글 단건 조회
    @Transactional(readOnly = true)
    public CommentReadSingleResponseDto getComment(Long postId, Long commentId) {
        Post post = postRepository.findById(postId).orElseThrow(
                () -> new IllegalArgumentException("해당 게시물이 존재하지 않습니다.")
        );

        Comment comment = commentRepository.findById(commentId).orElseThrow(
                () -> new IllegalArgumentException("해당 댓글이 존재하지 않습니다.")
        );

        if(!post.getId().equals(comment.getPost().getId())) {
            throw new IllegalArgumentException("게시글에 해당 댓글이 존재하지 않습니다.");
        }

        return new CommentReadSingleResponseDto(
                post.getId(),
                comment.getId(),
                comment.getContent(),
                comment.getCreatedAt(),
                comment.getModifiedAt()
        );
    }

    // 댓글 수정 기능
    @Transactional
    public CommentUpdateResponseDto updateComment(Long userId, Long postId, Long commentId, CommentUpdateRequestDto commentUpdateRequestDto) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new IllegalArgumentException("해당 사용자가 존재하지 않습니다.")
        );

        Post post = postRepository.findById(postId).orElseThrow(
                () -> new IllegalArgumentException("해당 게시물이 존재하지 않습니다.")
        );

        Comment comment = commentRepository.findById(commentId).orElseThrow(
                () -> new IllegalArgumentException("해당 댓글이 존재하지 않습니다.")
        );

        if(!comment.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("댓글 작성자만 수정할 수 있습니다.");
        }

        comment.update(commentUpdateRequestDto.getContent());

        return new CommentUpdateResponseDto(
                post.getId(),
                user.getId(),
                comment.getId(),
                comment.getContent(),
                comment.getCreatedAt(),
                comment.getModifiedAt()
        );
    }

    // 댓글 삭제 기능
    @Transactional
    public void deleteComment(Long userId, Long postId, Long commentId) {
        userRepository.findById(userId).orElseThrow(
                () -> new IllegalArgumentException("해당 사용자가 존재하지 않습니다.")
        );

       postRepository.findById(postId).orElseThrow(
                () -> new IllegalArgumentException("해당 게시물이 존재하지 않습니다.")
        );

        Comment comment = commentRepository.findById(commentId).orElseThrow(
                () -> new IllegalArgumentException("해당 댓글이 존재하지 않습니다.")
        );

        if(!comment.getUser().getId().equals(userId)) {
            throw new IllegalArgumentException("댓글 작성자만 삭제할 수 있습니다.");
        }

        commentRepository.delete(comment);

    }
}
