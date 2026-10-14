package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionAllocationWorkflows {
    private DistributionAllocationWorkflows() {}

    public static DistributionAllocationWorkflow newDistributionAllocationWorkflow(DistributionAllocationStore store, Clock clock) {
        return new DistributionAllocationWorkflow(
                store,
                DistributionAllocationRules.defaultDistributionAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
