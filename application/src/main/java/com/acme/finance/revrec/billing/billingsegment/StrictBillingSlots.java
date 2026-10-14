package com.acme.finance.revrec.billing.billingsegment;

public final class StrictBillingSlots {
    private StrictBillingSlots() {}

    /** Starts a strict billing slot in status created. */
    public static StrictBillingSlot newStrictBillingSlot(String code, String title) {
        return new StrictBillingSlot(code, title, 0, 0, 0, false, 0, "", "", 0.0, StrictBillingSlotStatus.CREATED);
    }
}
