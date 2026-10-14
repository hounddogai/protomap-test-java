package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictAllocationCycleWorkflows {
    private StrictAllocationCycleWorkflows() {}

    public static StrictAllocationCycleService newStrictAllocationCycleService(StrictAllocationCycleStore store, Clock clock) {
        return new StrictAllocationCycleService(
                store,
                StrictAllocationCycleRules.defaultStrictAllocationCycleValidator(),
                clock,
                new ArrayList<>(),
                StrictAllocationCycleEngines.defaultStrictAllocationCycleEngine());
    }
}
