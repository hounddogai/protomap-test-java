package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationRequestWorkflows {
    private AllocationRequestWorkflows() {}

    public static AllocationRequestManager newAllocationRequestManager(AllocationRequestStore store, Clock clock) {
        return new AllocationRequestManager(
                store,
                AllocationRequestRules.defaultAllocationRequestValidator(),
                clock,
                new ArrayList<>(),
                AllocationRequestEngines.defaultAllocationRequestEngine());
    }
}
