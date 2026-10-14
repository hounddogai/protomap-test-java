package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationCycleWorkflows {
    private AllocationCycleWorkflows() {}

    public static AllocationCycleManager newAllocationCycleManager(AllocationCycleStore store, Clock clock, Registry flags) {
        return new AllocationCycleManager(
                store,
                AllocationCycleRules.defaultAllocationCycleValidator(),
                clock,
                new ArrayList<>(),
                AllocationCycleEngines.defaultAllocationCycleEngine(flags));
    }
}
