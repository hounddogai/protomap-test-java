package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackDistributionManifestWorkflows {
    private FallbackDistributionManifestWorkflows() {}

    public static FallbackDistributionManifestWorkflow newFallbackDistributionManifestWorkflow(FallbackDistributionManifestStore store, Clock clock, Registry flags) {
        return new FallbackDistributionManifestWorkflow(
                store,
                FallbackDistributionManifestRules.defaultFallbackDistributionManifestValidator(),
                clock,
                new ArrayList<>(),
                FallbackDistributionManifestEngines.defaultFallbackDistributionManifestEngine(flags));
    }
}
