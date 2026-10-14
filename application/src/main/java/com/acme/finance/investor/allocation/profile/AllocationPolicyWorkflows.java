package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationPolicyWorkflows {
    private AllocationPolicyWorkflows() {}

    public static AllocationPolicyWorkflow newAllocationPolicyWorkflow(AllocationPolicyStore store, Clock clock) {
        return new AllocationPolicyWorkflow(
                store,
                AllocationPolicyRules.defaultAllocationPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
