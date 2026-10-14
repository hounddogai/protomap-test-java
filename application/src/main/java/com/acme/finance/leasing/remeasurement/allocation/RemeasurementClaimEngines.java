package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementClaimEngines {
    private RemeasurementClaimEngines() {}

    public static RemeasurementClaimEngine defaultRemeasurementClaimEngine(Registry flags) {
        return new RemeasurementClaimEngine(
                new ArrayList<>(List.of(
                        new TieredRemeasurementClaimAdjuster(
                                new ArrayList<>(List.of(4251.0, 5846.0, 7916.0, 8518.0)),
                                new ArrayList<>(List.of(1.04, 1.15, 0.95, 0.88))),
                        new FlaggedRemeasurementClaimAdjuster(flags, "remeasurement-claim-default", 1.8),
                        new CapRemeasurementClaimAdjuster(20519.0),
                        new MinimumRemeasurementClaimAdjuster(26.1),
                        new RoundingRemeasurementClaimAdjuster(0.25),
                        new PercentRemeasurementClaimAdjuster(8.8))),
                new ArrayList<>(),
                3.6,
                2934.4);
    }
}
