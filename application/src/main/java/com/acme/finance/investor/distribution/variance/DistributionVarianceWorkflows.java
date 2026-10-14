package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionVarianceWorkflows {
    private DistributionVarianceWorkflows() {}

    public static DistributionVarianceManager newDistributionVarianceManager(DistributionVarianceStore store, Clock clock) {
        return new DistributionVarianceManager(
                store,
                DistributionVarianceRules.defaultDistributionVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
