package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionEstimateWorkflows {
    private DistributionEstimateWorkflows() {}

    public static DistributionEstimateWorkflow newDistributionEstimateWorkflow(DistributionEstimateStore store, Clock clock) {
        return new DistributionEstimateWorkflow(
                store,
                DistributionEstimateRules.defaultDistributionEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
