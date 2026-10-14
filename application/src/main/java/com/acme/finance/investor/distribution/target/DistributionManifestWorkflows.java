package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionManifestWorkflows {
    private DistributionManifestWorkflows() {}

    public static DistributionManifestCoordinator newDistributionManifestCoordinator(DistributionManifestStore store, Clock clock) {
        return new DistributionManifestCoordinator(
                store,
                DistributionManifestRules.defaultDistributionManifestValidator(),
                clock,
                new ArrayList<>(),
                DistributionManifestEngines.defaultDistributionManifestEngine());
    }
}
