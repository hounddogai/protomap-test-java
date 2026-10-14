package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictScheduleSlotWorkflows {
    private StrictScheduleSlotWorkflows() {}

    public static StrictScheduleSlotDesk newStrictScheduleSlotDesk(StrictScheduleSlotStore store, Clock clock) {
        return new StrictScheduleSlotDesk(
                store,
                StrictScheduleSlotRules.defaultStrictScheduleSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
