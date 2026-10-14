package com.acme.finance.spendctl.purchasecard.cardquota;

public final class PurchaseCardTargets {
    private PurchaseCardTargets() {}

    /** Starts a purchase card target in status draft. */
    public static PurchaseCardTarget newPurchaseCardTarget(String code, String title) {
        return new PurchaseCardTarget(code, title, "", "", 0.0, 0.0, 0, 0, PurchaseCardTargetStatus.DRAFT);
    }
}
