package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationSegmentWorkflows {
    private AllocationSegmentWorkflows() {}

    public static AllocationSegmentService newAllocationSegmentService(AllocationSegmentStore store, Clock clock, Registry flags) {
        return new AllocationSegmentService(
                store,
                AllocationSegmentRules.defaultAllocationSegmentValidator(),
                clock,
                new ArrayList<>(),
                AllocationSegmentEngines.defaultAllocationSegmentEngine(flags));
    }
}
