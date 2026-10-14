package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackVarianceManifestWorkflows {
    private FallbackVarianceManifestWorkflows() {}

    public static FallbackVarianceManifestManager newFallbackVarianceManifestManager(FallbackVarianceManifestStore store, Clock clock) {
        return new FallbackVarianceManifestManager(
                store,
                FallbackVarianceManifestRules.defaultFallbackVarianceManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
