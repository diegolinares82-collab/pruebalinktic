package com.example.demo.Dtos;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(@NotBlank
String title,
String description)
{

}
