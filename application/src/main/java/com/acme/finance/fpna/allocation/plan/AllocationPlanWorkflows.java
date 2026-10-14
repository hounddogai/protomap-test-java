package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationPlanWorkflows {
    private AllocationPlanWorkflows() {}

    public static AllocationPlanManager newAllocationPlanManager(AllocationPlanStore store, Clock clock) {
        return new AllocationPlanManager(
                store,
                AllocationPlanRules.defaultAllocationPlanValidator(),
                clock,
                new ArrayList<>(),
                AllocationPlanEngines.defaultAllocationPlanEngine());
    }
}
