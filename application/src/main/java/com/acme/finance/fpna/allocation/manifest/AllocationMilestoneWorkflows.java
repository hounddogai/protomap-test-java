package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationMilestoneWorkflows {
    private AllocationMilestoneWorkflows() {}

    public static AllocationMilestoneDesk newAllocationMilestoneDesk(AllocationMilestoneStore store, Clock clock) {
        return new AllocationMilestoneDesk(
                store,
                AllocationMilestoneRules.defaultAllocationMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}
