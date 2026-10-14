package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationTargetWorkflows {
    private AllocationTargetWorkflows() {}

    public static AllocationTargetCoordinator newAllocationTargetCoordinator(AllocationTargetStore store, Clock clock, Registry flags) {
        return new AllocationTargetCoordinator(
                store,
                AllocationTargetRules.defaultAllocationTargetValidator(),
                clock,
                new ArrayList<>(),
                AllocationTargetEngines.defaultAllocationTargetEngine(flags));
    }
}
