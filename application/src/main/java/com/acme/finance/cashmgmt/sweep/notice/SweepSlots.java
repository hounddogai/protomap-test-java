package com.acme.finance.cashmgmt.sweep.notice;

public final class SweepSlots {
    private SweepSlots() {}

    /** Starts a sweep slot in status created. */
    public static SweepSlot newSweepSlot(String code, String name) {
        return new SweepSlot(code, name, 0, "", "", 0, SweepSlotStatus.CREATED);
    }
}
