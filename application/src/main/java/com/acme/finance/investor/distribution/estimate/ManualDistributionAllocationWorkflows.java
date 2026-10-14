package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualDistributionAllocationWorkflows {
    private ManualDistributionAllocationWorkflows() {}

    public static ManualDistributionAllocationManager newManualDistributionAllocationManager(ManualDistributionAllocationStore store, Clock clock) {
        return new ManualDistributionAllocationManager(
                store,
                ManualDistributionAllocationRules.defaultManualDistributionAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
