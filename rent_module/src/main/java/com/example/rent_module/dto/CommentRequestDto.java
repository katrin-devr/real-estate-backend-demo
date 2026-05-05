package com.example.rent_module.dto;

import lombok.Data;
@Data
public class CommentRequestDto {
    private String comment;
    private Integer grade;
    private Long apartmentId;
    private UserRequestDto user;
}
