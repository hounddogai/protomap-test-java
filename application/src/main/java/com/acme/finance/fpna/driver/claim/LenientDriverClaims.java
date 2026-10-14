package com.acme.finance.fpna.driver.claim;

public final class LenientDriverClaims {
    private LenientDriverClaims() {}

    /** Starts a lenient driver claim in status new. */
    public static LenientDriverClaim newLenientDriverClaim(String code, String title) {
        return new LenientDriverClaim(code, title, false, 0, 0.0, 0.0, 0, LenientDriverClaimStatus.NEW);
    }
}
