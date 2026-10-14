package com.acme.finance.regreport.validation.rollup;

public final class GlobalValidationClaims {
    private GlobalValidationClaims() {}

    /** Starts a global validation claim in status proposed. */
    public static GlobalValidationClaim newGlobalValidationClaim(String code, String label) {
        return new GlobalValidationClaim(code, label, "", 0, false, "", GlobalValidationClaimStatus.PROPOSED);
    }
}
