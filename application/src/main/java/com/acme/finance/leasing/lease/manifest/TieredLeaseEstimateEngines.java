package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredLeaseEstimateEngines {
    private TieredLeaseEstimateEngines() {}

    public static TieredLeaseEstimateEngine defaultTieredLeaseEstimateEngine() {
        return new TieredLeaseEstimateEngine(
                new ArrayList<>(List.of(
                        new TieredTieredLeaseEstimateAdjuster(
                                new ArrayList<>(List.of(2361.0, 3040.0, 5082.0, 7330.0)),
                                new ArrayList<>(List.of(0.99, 0.97, 1.0, 1.17))),
                        new SourceTieredLeaseEstimateAdjuster(
                                new HashMap<>(Map.of("north", 1.13, "east", 0.81, "central", 1.21))),
                        new PercentTieredLeaseEstimateAdjuster(-10.8),
                        new MinimumTieredLeaseEstimateAdjuster(4.2))),
                new ArrayList<>(),
                0.2,
                35725.9);
    }
}
