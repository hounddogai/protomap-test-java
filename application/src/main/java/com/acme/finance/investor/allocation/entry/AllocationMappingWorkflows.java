package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationMappingWorkflows {
    private AllocationMappingWorkflows() {}

    public static AllocationMappingDesk newAllocationMappingDesk(AllocationMappingStore store, Clock clock) {
        return new AllocationMappingDesk(
                store,
                AllocationMappingRules.defaultAllocationMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
