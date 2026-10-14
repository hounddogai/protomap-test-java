package com.acme.finance.spendctl.purchasecard.cardmilestone;

public final class RegionalPurchaseCardAdjustments {
    private RegionalPurchaseCardAdjustments() {}

    /** Starts a regional purchase card adjustment in status draft. */
    public static RegionalPurchaseCardAdjustment newRegionalPurchaseCardAdjustment(String code, String label) {
        return new RegionalPurchaseCardAdjustment(
                code,
                label,
                "",
                0,
                0,
                "",
                "",
                0.0,
                0.0,
                RegionalPurchaseCardAdjustmentStatus.DRAFT);
    }
}
