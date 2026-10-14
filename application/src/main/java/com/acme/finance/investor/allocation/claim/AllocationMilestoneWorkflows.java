package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationMilestoneWorkflows {
    private AllocationMilestoneWorkflows() {}

    public static AllocationMilestoneWorkflow newAllocationMilestoneWorkflow(AllocationMilestoneStore store, Clock clock) {
        return new AllocationMilestoneWorkflow(
                store,
                AllocationMilestoneRules.defaultAllocationMilestoneValidator(),
                clock,
                new ArrayList<>(),
                AllocationMilestoneEngines.defaultAllocationMilestoneEngine());
    }
}
