package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionReviewWorkflows {
    private DistributionReviewWorkflows() {}

    public static DistributionReviewWorkflow newDistributionReviewWorkflow(DistributionReviewStore store, Clock clock) {
        return new DistributionReviewWorkflow(
                store,
                DistributionReviewRules.defaultDistributionReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
