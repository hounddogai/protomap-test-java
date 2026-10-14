package com.acme.finance.spendctl.purchasecard.score;

public final class LegacyPurchaseCardSlots {
    private LegacyPurchaseCardSlots() {}

    /** Starts a legacy purchase card slot in status draft. */
    public static LegacyPurchaseCardSlot newLegacyPurchaseCardSlot(String code, String label) {
        return new LegacyPurchaseCardSlot(code, label, "", 0.0, "", LegacyPurchaseCardSlotStatus.DRAFT);
    }
}
