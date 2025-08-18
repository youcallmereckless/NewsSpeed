package org.example.newspeed.service;

import lombok.RequiredArgsConstructor;
import org.example.newspeed.domain.Comment;
import org.example.newspeed.domain.Post;
import org.example.newspeed.domain.User;
import org.example.newspeed.dto.reponse.CommentCreateResponseDto;
import org.example.newspeed.dto.reponse.CommentReadAllResponseDto;
import org.example.newspeed.dto.reponse.CommentReadSingleResponseDto;
import org.example.newspeed.dto.request.CommentCreateRequestDto;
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


}
