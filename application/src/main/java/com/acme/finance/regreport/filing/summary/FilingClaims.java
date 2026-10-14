package com.acme.finance.regreport.filing.summary;

public final class FilingClaims {
    private FilingClaims() {}

    /** Starts a filing claim in status proposed. */
    public static FilingClaim newFilingClaim(String code, String title) {
        return new FilingClaim(code, title, 0.0, 0.0, "", "", 0, 0, FilingClaimStatus.PROPOSED);
    }
}
