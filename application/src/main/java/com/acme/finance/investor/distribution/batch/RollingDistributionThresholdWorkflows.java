package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingDistributionThresholdWorkflows {
    private RollingDistributionThresholdWorkflows() {}

    public static RollingDistributionThresholdDesk newRollingDistributionThresholdDesk(RollingDistributionThresholdStore store, Clock clock) {
        return new RollingDistributionThresholdDesk(
                store,
                RollingDistributionThresholdRules.defaultRollingDistributionThresholdValidator(),
                clock,
                new ArrayList<>());
    }
}
