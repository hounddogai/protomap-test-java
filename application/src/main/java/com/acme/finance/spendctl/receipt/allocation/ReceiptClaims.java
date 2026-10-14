package com.acme.finance.spendctl.receipt.allocation;

public final class ReceiptClaims {
    private ReceiptClaims() {}

    /** Starts a receipt claim in status proposed. */
    public static ReceiptClaim newReceiptClaim(String code, String title) {
        return new ReceiptClaim(code, title, "", 0, 0.0, 0, ReceiptClaimStatus.PROPOSED);
    }
}
