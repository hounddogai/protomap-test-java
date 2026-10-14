package com.acme.finance.spendctl.purchasecard.bundle;

public final class PurchaseCardSlots {
    private PurchaseCardSlots() {}

    /** Starts a purchase card slot in status draft. */
    public static PurchaseCardSlot newPurchaseCardSlot(String code, String title) {
        return new PurchaseCardSlot(code, title, 0.0, false, 0, 0, PurchaseCardSlotStatus.DRAFT);
    }
}
