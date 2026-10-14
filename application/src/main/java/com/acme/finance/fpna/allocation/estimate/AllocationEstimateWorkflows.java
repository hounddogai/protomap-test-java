package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationEstimateWorkflows {
    private AllocationEstimateWorkflows() {}

    public static AllocationEstimateWorkflow newAllocationEstimateWorkflow(AllocationEstimateStore store, Clock clock, Registry flags) {
        return new AllocationEstimateWorkflow(
                store,
                AllocationEstimateRules.defaultAllocationEstimateValidator(),
                clock,
                new ArrayList<>(),
                AllocationEstimateEngines.defaultAllocationEstimateEngine(flags));
    }
}
