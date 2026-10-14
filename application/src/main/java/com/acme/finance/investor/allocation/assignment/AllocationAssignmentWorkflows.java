package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationAssignmentWorkflows {
    private AllocationAssignmentWorkflows() {}

    public static AllocationAssignmentWorkflow newAllocationAssignmentWorkflow(AllocationAssignmentStore store, Clock clock) {
        return new AllocationAssignmentWorkflow(
                store,
                AllocationAssignmentRules.defaultAllocationAssignmentValidator(),
                clock,
                new ArrayList<>(),
                AllocationAssignmentEngines.defaultAllocationAssignmentEngine());
    }
}
