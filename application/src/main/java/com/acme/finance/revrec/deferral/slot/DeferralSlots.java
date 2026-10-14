package com.acme.finance.revrec.deferral.slot;

public final class DeferralSlots {
    private DeferralSlots() {}

    /** Starts a deferral slot in status requested. */
    public static DeferralSlot newDeferralSlot(String code, String title) {
        return new DeferralSlot(code, title, false, "", "", 0, DeferralSlotStatus.REQUESTED);
    }
}
