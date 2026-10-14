package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationBundleWorkflows {
    private AllocationBundleWorkflows() {}

    public static AllocationBundleWorkflow newAllocationBundleWorkflow(AllocationBundleStore store, Clock clock, Registry flags) {
        return new AllocationBundleWorkflow(
                store,
                AllocationBundleRules.defaultAllocationBundleValidator(),
                clock,
                new ArrayList<>(),
                AllocationBundleEngines.defaultAllocationBundleEngine(flags));
    }
}
