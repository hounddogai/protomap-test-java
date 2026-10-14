package com.acme.finance.investor.nav.slot;

public final class ScheduledNavSlots {
    private ScheduledNavSlots() {}

    /** Starts a scheduled nav slot in status idle. */
    public static ScheduledNavSlot newScheduledNavSlot(String code, String label) {
        return new ScheduledNavSlot(code, label, "", "", 0.0, 0.0, 0, ScheduledNavSlotStatus.IDLE);
    }
}
