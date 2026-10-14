package com.acme.finance.spendctl.purchasecard.budget;

public final class PurchaseCardGroups {
    private PurchaseCardGroups() {}

    /** Starts a purchase card group in status created. */
    public static PurchaseCardGroup newPurchaseCardGroup(String code, String title) {
        return new PurchaseCardGroup(code, title, "", "", "", 0.0, 0, 0.0, 0.0, PurchaseCardGroupStatus.CREATED);
    }
}
