package com.acme.finance.investor.capitalcall.claim;

public final class CapitalCallClaims {
    private CapitalCallClaims() {}

    /** Starts a capital call claim in status open. */
    public static CapitalCallClaim newCapitalCallClaim(String code, String title) {
        return new CapitalCallClaim(code, title, 0.0, "", false, "", 0.0, CapitalCallClaimStatus.OPEN);
    }
}
