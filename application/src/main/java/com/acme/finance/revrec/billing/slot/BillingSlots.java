package com.acme.finance.revrec.billing.slot;

public final class BillingSlots {
    private BillingSlots() {}

    /** Starts a billing slot in status draft. */
    public static BillingSlot newBillingSlot(String code, String label) {
        return new BillingSlot(code, label, "", "", "", "", "", 0, 0, 0.0, BillingSlotStatus.DRAFT);
    }
}
