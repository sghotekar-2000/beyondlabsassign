package com.example.assignment.exception;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import com.example.assignment.security.ForbiddenException;

import jakarta.validation.ValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle ValidationException → 400 Bad Request
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidation(ValidationException ex) {
        return ResponseEntity.badRequest().body(Map.of(
                "error", "VALIDATION_ERROR",
                "message", ex.getMessage(),
                "timestamp", Instant.now()
        ));
    }

    // Handle ForbiddenException → 403 Forbidden
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<?> handleForbidden(ForbiddenException ex) {
        return ResponseEntity.status(403).body(Map.of(
                "error", "FORBIDDEN",
                "message", ex.getMessage(),
                "timestamp", Instant.now()
        ));
    }

    // Handle ResponseStatusException → e.g., 404 Not Found
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatus(ResponseStatusException ex) {
        return ResponseEntity.status(ex.getStatusCode().value()).body(Map.of(
                "error", "NOT_FOUND",
                "message", ex.getReason(),
                "timestamp", Instant.now()
        ));
    }
}
