package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientDistributionManifestWorkflows {
    private LenientDistributionManifestWorkflows() {}

    public static LenientDistributionManifestService newLenientDistributionManifestService(LenientDistributionManifestStore store, Clock clock) {
        return new LenientDistributionManifestService(
                store,
                LenientDistributionManifestRules.defaultLenientDistributionManifestValidator(),
                clock,
                new ArrayList<>(),
                LenientDistributionManifestEngines.defaultLenientDistributionManifestEngine());
    }
}
