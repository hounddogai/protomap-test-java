package com.acme.finance.cashmgmt.sweep.slot;

public final class DefaultSweepSlots {
    private DefaultSweepSlots() {}

    /** Starts a default sweep slot in status new. */
    public static DefaultSweepSlot newDefaultSweepSlot(String code, String title) {
        return new DefaultSweepSlot(code, title, 0, "", "", "", DefaultSweepSlotStatus.NEW);
    }
}
