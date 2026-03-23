package com.projects.paymentservice.exception;

public class DuplicateResourceException extends ApiException {
    public DuplicateResourceException(String message) {
        super(message, 409);
    }

    public DuplicateResourceException(String message, Throwable cause) {
        super(message, cause, 409);
    }
}
