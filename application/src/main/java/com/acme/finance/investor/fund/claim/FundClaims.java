package com.acme.finance.investor.fund.claim;

public final class FundClaims {
    private FundClaims() {}

    /** Starts a fund claim in status created. */
    public static FundClaim newFundClaim(String code, String title) {
        return new FundClaim(code, title, 0.0, "", 0, "", "", FundClaimStatus.CREATED);
    }
}
