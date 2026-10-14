package com.acme.finance.spendctl.purchasecard.policy;

public final class ManualPurchaseCardSlots {
    private ManualPurchaseCardSlots() {}

    /** Starts a manual purchase card slot in status planned. */
    public static ManualPurchaseCardSlot newManualPurchaseCardSlot(String code, String label) {
        return new ManualPurchaseCardSlot(code, label, 0, "", 0.0, "", ManualPurchaseCardSlotStatus.PLANNED);
    }
}
