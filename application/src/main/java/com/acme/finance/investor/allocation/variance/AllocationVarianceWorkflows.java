package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationVarianceWorkflows {
    private AllocationVarianceWorkflows() {}

    public static AllocationVarianceService newAllocationVarianceService(AllocationVarianceStore store, Clock clock) {
        return new AllocationVarianceService(
                store,
                AllocationVarianceRules.defaultAllocationVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
