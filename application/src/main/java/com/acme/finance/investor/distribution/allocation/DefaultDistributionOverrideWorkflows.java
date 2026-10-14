package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultDistributionOverrideWorkflows {
    private DefaultDistributionOverrideWorkflows() {}

    public static DefaultDistributionOverrideManager newDefaultDistributionOverrideManager(DefaultDistributionOverrideStore store, Clock clock) {
        return new DefaultDistributionOverrideManager(
                store,
                DefaultDistributionOverrideRules.defaultDefaultDistributionOverrideValidator(),
                clock,
                new ArrayList<>(),
                DefaultDistributionOverrideEngines.defaultDefaultDistributionOverrideEngine());
    }
}
