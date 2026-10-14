package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationAdjustmentWorkflows {
    private AllocationAdjustmentWorkflows() {}

    public static AllocationAdjustmentWorkflow newAllocationAdjustmentWorkflow(AllocationAdjustmentStore store, Clock clock) {
        return new AllocationAdjustmentWorkflow(
                store,
                AllocationAdjustmentRules.defaultAllocationAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
