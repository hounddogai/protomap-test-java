package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyDistributionEstimateWorkflows {
    private LegacyDistributionEstimateWorkflows() {}

    public static LegacyDistributionEstimateDesk newLegacyDistributionEstimateDesk(LegacyDistributionEstimateStore store, Clock clock, Registry flags) {
        return new LegacyDistributionEstimateDesk(
                store,
                LegacyDistributionEstimateRules.defaultLegacyDistributionEstimateValidator(),
                clock,
                new ArrayList<>(),
                LegacyDistributionEstimateEngines.defaultLegacyDistributionEstimateEngine(flags));
    }
}
