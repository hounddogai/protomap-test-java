package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRemeasurementDigestEngines {
    private FallbackRemeasurementDigestEngines() {}

    public static FallbackRemeasurementDigestEngine defaultFallbackRemeasurementDigestEngine() {
        return new FallbackRemeasurementDigestEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackRemeasurementDigestAdjuster(-4.3),
                        new TieredFallbackRemeasurementDigestAdjuster(
                                new ArrayList<>(List.of(1487.0, 1745.0, 3072.0, 8472.0)),
                                new ArrayList<>(List.of(1.0, 0.88, 1.06, 0.84))),
                        new MinimumFallbackRemeasurementDigestAdjuster(31.0),
                        new RoundingFallbackRemeasurementDigestAdjuster(5.0))),
                new ArrayList<>(),
                1.5,
                84510.9);
    }
}
