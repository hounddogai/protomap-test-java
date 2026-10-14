package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalDistributionManifestWorkflows {
    private RegionalDistributionManifestWorkflows() {}

    public static RegionalDistributionManifestService newRegionalDistributionManifestService(RegionalDistributionManifestStore store, Clock clock) {
        return new RegionalDistributionManifestService(
                store,
                RegionalDistributionManifestRules.defaultRegionalDistributionManifestValidator(),
                clock,
                new ArrayList<>(),
                RegionalDistributionManifestEngines.defaultRegionalDistributionManifestEngine());
    }
}
