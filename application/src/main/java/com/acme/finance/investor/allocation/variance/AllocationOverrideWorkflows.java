package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationOverrideWorkflows {
    private AllocationOverrideWorkflows() {}

    public static AllocationOverrideService newAllocationOverrideService(AllocationOverrideStore store, Clock clock) {
        return new AllocationOverrideService(
                store,
                AllocationOverrideRules.defaultAllocationOverrideValidator(),
                clock,
                new ArrayList<>(),
                AllocationOverrideEngines.defaultAllocationOverrideEngine());
    }
}
