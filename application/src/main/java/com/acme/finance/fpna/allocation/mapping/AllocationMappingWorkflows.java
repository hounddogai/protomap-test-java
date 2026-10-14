package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationMappingWorkflows {
    private AllocationMappingWorkflows() {}

    public static AllocationMappingDesk newAllocationMappingDesk(AllocationMappingStore store, Clock clock, Registry flags) {
        return new AllocationMappingDesk(
                store,
                AllocationMappingRules.defaultAllocationMappingValidator(),
                clock,
                new ArrayList<>(),
                AllocationMappingEngines.defaultAllocationMappingEngine(flags));
    }
}
