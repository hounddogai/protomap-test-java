package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationBatchWorkflows {
    private AllocationBatchWorkflows() {}

    public static AllocationBatchCoordinator newAllocationBatchCoordinator(AllocationBatchStore store, Clock clock, Registry flags) {
        return new AllocationBatchCoordinator(
                store,
                AllocationBatchRules.defaultAllocationBatchValidator(),
                clock,
                new ArrayList<>(),
                AllocationBatchEngines.defaultAllocationBatchEngine(flags));
    }
}
