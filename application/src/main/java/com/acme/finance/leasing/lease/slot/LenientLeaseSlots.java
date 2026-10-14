package com.acme.finance.leasing.lease.slot;

public final class LenientLeaseSlots {
    private LenientLeaseSlots() {}

    /** Starts a lenient lease slot in status draft. */
    public static LenientLeaseSlot newLenientLeaseSlot(String code, String title) {
        return new LenientLeaseSlot(code, title, 0.0, false, 0, LenientLeaseSlotStatus.DRAFT);
    }
}
