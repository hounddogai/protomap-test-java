package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceManifestWorkflows {
    private VarianceManifestWorkflows() {}

    public static VarianceManifestManager newVarianceManifestManager(VarianceManifestStore store, Clock clock) {
        return new VarianceManifestManager(
                store,
                VarianceManifestRules.defaultVarianceManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
