package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionRequestWorkflows {
    private DistributionRequestWorkflows() {}

    public static DistributionRequestService newDistributionRequestService(DistributionRequestStore store, Clock clock) {
        return new DistributionRequestService(
                store,
                DistributionRequestRules.defaultDistributionRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
