package com.acme.finance.regreport.validation.request;

public final class ValidationRequests {
    private ValidationRequests() {}

    /** Starts a validation request in status idle. */
    public static ValidationRequest newValidationRequest(String code, String title) {
        return new ValidationRequest(code, title, 0, 0.0, 0.0, 0.0, "", 0.0, 0, 0, 0.0, ValidationRequestStatus.IDLE);
    }
}
