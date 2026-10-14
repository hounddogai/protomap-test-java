package com.acme.finance.closeops.elimination.draft;

public final class ScheduledEliminationSlots {
    private ScheduledEliminationSlots() {}

    /** Starts a scheduled elimination slot in status draft. */
    public static ScheduledEliminationSlot newScheduledEliminationSlot(String code, String label) {
        return new ScheduledEliminationSlot(code, label, "", 0.0, "", false, 0.0, ScheduledEliminationSlotStatus.DRAFT);
    }
}
