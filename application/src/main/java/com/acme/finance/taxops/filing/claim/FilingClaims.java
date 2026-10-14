package com.acme.finance.taxops.filing.claim;

public final class FilingClaims {
    private FilingClaims() {}

    /** Starts a filing claim in status new. */
    public static FilingClaim newFilingClaim(String code, String title) {
        return new FilingClaim(code, title, "", 0.0, "", 0, 0.0, 0.0, FilingClaimStatus.NEW);
    }
}
