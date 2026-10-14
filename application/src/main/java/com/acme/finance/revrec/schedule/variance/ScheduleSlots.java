package com.acme.finance.revrec.schedule.variance;

public final class ScheduleSlots {
    private ScheduleSlots() {}

    /** Starts a schedule slot in status created. */
    public static ScheduleSlot newScheduleSlot(String code, String name) {
        return new ScheduleSlot(code, name, 0, "", 0, "", 0.0, "", ScheduleSlotStatus.CREATED);
    }
}
