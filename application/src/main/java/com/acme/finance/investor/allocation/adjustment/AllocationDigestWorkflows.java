package com.acme.finance.investor.allocation.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationDigestWorkflows {
    private AllocationDigestWorkflows() {}

    public static AllocationDigestWorkflow newAllocationDigestWorkflow(AllocationDigestStore store, Clock clock, Registry flags) {
        return new AllocationDigestWorkflow(
                store,
                AllocationDigestRules.defaultAllocationDigestValidator(),
                clock,
                new ArrayList<>(),
                AllocationDigestEngines.defaultAllocationDigestEngine(flags));
    }
}
