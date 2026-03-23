package com.projects.paymentservice.exception;

public class ValidationException extends ApiException {
    public ValidationException(String message) {
        super(message, 400);
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause, 400);
    }
}