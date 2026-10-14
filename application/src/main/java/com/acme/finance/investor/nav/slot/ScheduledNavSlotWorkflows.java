package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledNavSlotWorkflows {
    private ScheduledNavSlotWorkflows() {}

    public static ScheduledNavSlotService newScheduledNavSlotService(ScheduledNavSlotStore store, Clock clock) {
        return new ScheduledNavSlotService(
                store,
                ScheduledNavSlotRules.defaultScheduledNavSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
