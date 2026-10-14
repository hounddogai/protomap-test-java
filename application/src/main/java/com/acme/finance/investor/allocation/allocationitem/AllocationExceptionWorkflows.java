package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationExceptionWorkflows {
    private AllocationExceptionWorkflows() {}

    public static AllocationExceptionManager newAllocationExceptionManager(AllocationExceptionStore store, Clock clock, Registry flags) {
        return new AllocationExceptionManager(
                store,
                AllocationExceptionRules.defaultAllocationExceptionValidator(),
                clock,
                new ArrayList<>(),
                AllocationExceptionEngines.defaultAllocationExceptionEngine(flags));
    }
}
