package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationVarianceWorkflows {
    private AllocationVarianceWorkflows() {}

    public static AllocationVarianceWorkflow newAllocationVarianceWorkflow(AllocationVarianceStore store, Clock clock) {
        return new AllocationVarianceWorkflow(
                store,
                AllocationVarianceRules.defaultAllocationVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
