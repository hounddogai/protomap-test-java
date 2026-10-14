package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationBaselineWorkflows {
    private AllocationBaselineWorkflows() {}

    public static AllocationBaselineCoordinator newAllocationBaselineCoordinator(AllocationBaselineStore store, Clock clock, Registry flags) {
        return new AllocationBaselineCoordinator(
                store,
                AllocationBaselineRules.defaultAllocationBaselineValidator(),
                clock,
                new ArrayList<>(),
                AllocationBaselineEngines.defaultAllocationBaselineEngine(flags));
    }
}
