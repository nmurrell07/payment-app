package com.projects.paymentservice.exception;

public class InvalidStatusException extends ApiException {
    public InvalidStatusException(String message) {
        super(message, 422);
    }

    public InvalidStatusException(String message, Throwable cause) {
        super(message, cause, 422);
    }
}
