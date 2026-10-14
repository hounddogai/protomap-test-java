package com.acme.finance.spendctl.receipt.review;

public final class AdaptiveReceiptClaims {
    private AdaptiveReceiptClaims() {}

    /** Starts a adaptive receipt claim in status new. */
    public static AdaptiveReceiptClaim newAdaptiveReceiptClaim(String code, String label) {
        return new AdaptiveReceiptClaim(code, label, 0, "", 0.0, 0, 0, false, "", AdaptiveReceiptClaimStatus.NEW);
    }
}
