package com.acme.finance.spendctl.purchasecard.adjustment;

public final class PurchaseCardAdjustments {
    private PurchaseCardAdjustments() {}

    /** Starts a purchase card adjustment in status idle. */
    public static PurchaseCardAdjustment newPurchaseCardAdjustment(String code, String name) {
        return new PurchaseCardAdjustment(code, name, 0, 0, "", 0, 0.0, PurchaseCardAdjustmentStatus.IDLE);
    }
}
