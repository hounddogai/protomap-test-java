package com.acme.finance.leasing.remeasurement.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackRemeasurementSnapshotEngines {
    private FallbackRemeasurementSnapshotEngines() {}

    public static FallbackRemeasurementSnapshotEngine defaultFallbackRemeasurementSnapshotEngine() {
        return new FallbackRemeasurementSnapshotEngine(
                new ArrayList<>(List.of(
                        new CapFallbackRemeasurementSnapshotAdjuster(44621.0),
                        new MinimumFallbackRemeasurementSnapshotAdjuster(24.2),
                        new FallbackRemeasurementSnapshotAmountOffsetAdjuster(1.46),
                        new CountryFallbackRemeasurementSnapshotAdjuster(
                                new HashMap<>(Map.of("retail", 0.94, "central", 0.9, "south", 0.93))),
                        new RoundingFallbackRemeasurementSnapshotAdjuster(1.0),
                        new TieredFallbackRemeasurementSnapshotAdjuster(
                                new ArrayList<>(List.of(1377.0, 5597.0, 7362.0, 8778.0)),
                                new ArrayList<>(List.of(0.86, 1.04, 1.04, 1.13))))),
                new ArrayList<>(),
                3.9,
                94507.7);
    }
}
