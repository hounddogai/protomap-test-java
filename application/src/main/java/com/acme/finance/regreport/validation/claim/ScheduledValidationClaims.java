package com.acme.finance.regreport.validation.claim;

public final class ScheduledValidationClaims {
    private ScheduledValidationClaims() {}

    /** Starts a scheduled validation claim in status requested. */
    public static ScheduledValidationClaim newScheduledValidationClaim(String code, String name) {
        return new ScheduledValidationClaim(
                code,
                name,
                "",
                "",
                0,
                0.0,
                0.0,
                0.0,
                ScheduledValidationClaimStatus.REQUESTED);
    }
}
