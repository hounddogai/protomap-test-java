package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PeriodCloseSlotWorkflows {
    private PeriodCloseSlotWorkflows() {}

    public static PeriodCloseSlotService newPeriodCloseSlotService(PeriodCloseSlotStore store, Clock clock) {
        return new PeriodCloseSlotService(
                store,
                PeriodCloseSlotRules.defaultPeriodCloseSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
