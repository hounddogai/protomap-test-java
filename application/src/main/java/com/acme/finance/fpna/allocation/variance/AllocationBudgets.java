package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;

public final class AllocationBudgets {
    private AllocationBudgets() {}

    /** Starts a allocation budget in status idle. */
    public static AllocationBudget newAllocationBudget(String code, String name) {
        return new AllocationBudget(
                code,
                name,
                false,
                "",
                0,
                new ArrayList<>(),
                0,
                0,
                "",
                false,
                AllocationBudgetStatus.IDLE);
    }
}
