package com.acme.finance.regreport.validation.validationrequest;

public final class GlobalValidationRequests {
    private GlobalValidationRequests() {}

    /** Starts a global validation request in status idle. */
    public static GlobalValidationRequest newGlobalValidationRequest(String code, String title) {
        return new GlobalValidationRequest(code, title, false, 0, 0.0, "", 0, GlobalValidationRequestStatus.IDLE);
    }
}
