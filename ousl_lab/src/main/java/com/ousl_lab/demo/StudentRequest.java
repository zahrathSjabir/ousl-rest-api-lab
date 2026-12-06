package com.ousl_lab.demo;

public record StudentRequest(
        String studentId,
        String name,
        String email,
        String course
) {
}
