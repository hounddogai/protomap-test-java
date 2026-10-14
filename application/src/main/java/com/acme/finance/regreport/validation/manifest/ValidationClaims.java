package com.acme.finance.regreport.validation.manifest;

public final class ValidationClaims {
    private ValidationClaims() {}

    /** Starts a validation claim in status proposed. */
    public static ValidationClaim newValidationClaim(String code, String label) {
        return new ValidationClaim(code, label, "", 0.0, 0, "", 0, 0.0, 0, 0.0, "", ValidationClaimStatus.PROPOSED);
    }
}
