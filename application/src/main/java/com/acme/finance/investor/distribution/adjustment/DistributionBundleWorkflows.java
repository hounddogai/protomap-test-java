package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DistributionBundleWorkflows {
    private DistributionBundleWorkflows() {}

    public static DistributionBundleService newDistributionBundleService(DistributionBundleStore store, Clock clock, Registry flags) {
        return new DistributionBundleService(
                store,
                DistributionBundleRules.defaultDistributionBundleValidator(),
                clock,
                new ArrayList<>(),
                DistributionBundleEngines.defaultDistributionBundleEngine(flags));
    }
}
