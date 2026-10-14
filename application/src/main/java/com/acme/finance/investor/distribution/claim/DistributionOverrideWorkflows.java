package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionOverrideWorkflows {
    private DistributionOverrideWorkflows() {}

    public static DistributionOverrideManager newDistributionOverrideManager(DistributionOverrideStore store, Clock clock) {
        return new DistributionOverrideManager(
                store,
                DistributionOverrideRules.defaultDistributionOverrideValidator(),
                clock,
                new ArrayList<>(),
                DistributionOverrideEngines.defaultDistributionOverrideEngine());
    }
}
