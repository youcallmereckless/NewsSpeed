package org.example.newspeed.controller;

import lombok.RequiredArgsConstructor;
import org.example.newspeed.dto.reponse.CommentCreateResponseDto;
import org.example.newspeed.dto.reponse.CommentReadAllResponseDto;
import org.example.newspeed.dto.reponse.CommentReadSingleResponseDto;
import org.example.newspeed.dto.request.CommentCreateRequestDto;
import org.example.newspeed.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;


}
