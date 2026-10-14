package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingDistributionVarianceWorkflows {
    private RollingDistributionVarianceWorkflows() {}

    public static RollingDistributionVarianceService newRollingDistributionVarianceService(RollingDistributionVarianceStore store, Clock clock, Registry flags) {
        return new RollingDistributionVarianceService(
                store,
                RollingDistributionVarianceRules.defaultRollingDistributionVarianceValidator(),
                clock,
                new ArrayList<>(),
                RollingDistributionVarianceEngines.defaultRollingDistributionVarianceEngine(flags));
    }
}
