package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionWindowWorkflows {
    private DistributionWindowWorkflows() {}

    public static DistributionWindowService newDistributionWindowService(DistributionWindowStore store, Clock clock) {
        return new DistributionWindowService(
                store,
                DistributionWindowRules.defaultDistributionWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
