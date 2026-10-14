package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationBudgetWorkflows {
    private AllocationBudgetWorkflows() {}

    public static AllocationBudgetManager newAllocationBudgetManager(AllocationBudgetStore store, Clock clock) {
        return new AllocationBudgetManager(
                store,
                AllocationBudgetRules.defaultAllocationBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
