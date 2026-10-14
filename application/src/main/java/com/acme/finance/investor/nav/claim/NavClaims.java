package com.acme.finance.investor.nav.claim;

public final class NavClaims {
    private NavClaims() {}

    /** Starts a nav claim in status created. */
    public static NavClaim newNavClaim(String code, String name) {
        return new NavClaim(code, name, "", "", 0, NavClaimStatus.CREATED);
    }
}
