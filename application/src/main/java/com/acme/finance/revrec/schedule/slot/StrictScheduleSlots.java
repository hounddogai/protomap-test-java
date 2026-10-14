package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;

public final class StrictScheduleSlots {
    private StrictScheduleSlots() {}

    /** Starts a strict schedule slot in status created. */
    public static StrictScheduleSlot newStrictScheduleSlot(String code, String title) {
        return new StrictScheduleSlot(
                code,
                title,
                0.0,
                "",
                false,
                0,
                0.0,
                new ArrayList<>(),
                "",
                StrictScheduleSlotStatus.CREATED);
    }
}
