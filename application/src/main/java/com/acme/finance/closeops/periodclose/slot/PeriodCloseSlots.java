package com.acme.finance.closeops.periodclose.slot;

public final class PeriodCloseSlots {
    private PeriodCloseSlots() {}

    /** Starts a period close slot in status requested. */
    public static PeriodCloseSlot newPeriodCloseSlot(String code, String name) {
        return new PeriodCloseSlot(code, name, "", 0.0, 0.0, "", 0.0, false, "", 0.0, PeriodCloseSlotStatus.REQUESTED);
    }
}
