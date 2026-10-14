package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingAllocationSummaryWorkflows {
    private RollingAllocationSummaryWorkflows() {}

    public static RollingAllocationSummaryWorkflow newRollingAllocationSummaryWorkflow(RollingAllocationSummaryStore store, Clock clock) {
        return new RollingAllocationSummaryWorkflow(
                store,
                RollingAllocationSummaryRules.defaultRollingAllocationSummaryValidator(),
                clock,
                new ArrayList<>(),
                RollingAllocationSummaryEngines.defaultRollingAllocationSummaryEngine());
    }
}
