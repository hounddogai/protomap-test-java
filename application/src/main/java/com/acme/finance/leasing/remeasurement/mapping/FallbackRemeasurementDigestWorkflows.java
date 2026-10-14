package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackRemeasurementDigestWorkflows {
    private FallbackRemeasurementDigestWorkflows() {}

    public static FallbackRemeasurementDigestManager newFallbackRemeasurementDigestManager(FallbackRemeasurementDigestStore store, Clock clock) {
        return new FallbackRemeasurementDigestManager(
                store,
                FallbackRemeasurementDigestRules.defaultFallbackRemeasurementDigestValidator(),
                clock,
                new ArrayList<>(),
                FallbackRemeasurementDigestEngines.defaultFallbackRemeasurementDigestEngine());
    }
}
