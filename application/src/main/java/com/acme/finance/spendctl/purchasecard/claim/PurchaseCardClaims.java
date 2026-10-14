package com.acme.finance.spendctl.purchasecard.claim;

public final class PurchaseCardClaims {
    private PurchaseCardClaims() {}

    /** Starts a purchase card claim in status open. */
    public static PurchaseCardClaim newPurchaseCardClaim(String code, String title) {
        return new PurchaseCardClaim(code, title, 0.0, 0.0, 0, 0, PurchaseCardClaimStatus.OPEN);
    }
}
