package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationPreferenceWorkflows {
    private AllocationPreferenceWorkflows() {}

    public static AllocationPreferenceWorkflow newAllocationPreferenceWorkflow(AllocationPreferenceStore store, Clock clock, Registry flags) {
        return new AllocationPreferenceWorkflow(
                store,
                AllocationPreferenceRules.defaultAllocationPreferenceValidator(),
                clock,
                new ArrayList<>(),
                AllocationPreferenceEngines.defaultAllocationPreferenceEngine(flags));
    }
}
