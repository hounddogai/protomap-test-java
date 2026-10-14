package com.acme.finance.taxops.filing.filingclaim;

public final class RollingFilingClaims {
    private RollingFilingClaims() {}

    /** Starts a rolling filing claim in status new. */
    public static RollingFilingClaim newRollingFilingClaim(String code, String label) {
        return new RollingFilingClaim(code, label, 0, "", 0, RollingFilingClaimStatus.NEW);
    }
}
