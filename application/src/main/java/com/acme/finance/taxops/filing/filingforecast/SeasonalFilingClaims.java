package com.acme.finance.taxops.filing.filingforecast;

public final class SeasonalFilingClaims {
    private SeasonalFilingClaims() {}

    /** Starts a seasonal filing claim in status draft. */
    public static SeasonalFilingClaim newSeasonalFilingClaim(String code, String name) {
        return new SeasonalFilingClaim(code, name, "", 0, "", "", "", 0.0, SeasonalFilingClaimStatus.DRAFT);
    }
}
