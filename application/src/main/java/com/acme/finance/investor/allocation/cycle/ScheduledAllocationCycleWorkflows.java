package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledAllocationCycleWorkflows {
    private ScheduledAllocationCycleWorkflows() {}

    public static ScheduledAllocationCycleCoordinator newScheduledAllocationCycleCoordinator(ScheduledAllocationCycleStore store, Clock clock) {
        return new ScheduledAllocationCycleCoordinator(
                store,
                ScheduledAllocationCycleRules.defaultScheduledAllocationCycleValidator(),
                clock,
                new ArrayList<>(),
                ScheduledAllocationCycleEngines.defaultScheduledAllocationCycleEngine());
    }
}
