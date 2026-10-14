package com.acme.finance.investor.fund.variance;

public final class RegionalFundClaims {
    private RegionalFundClaims() {}

    /** Starts a regional fund claim in status created. */
    public static RegionalFundClaim newRegionalFundClaim(String code, String title) {
        return new RegionalFundClaim(code, title, "", 0.0, 0, RegionalFundClaimStatus.CREATED);
    }
}
