package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public final class PendingRemeasurementRollupEngines {
    private PendingRemeasurementRollupEngines() {}

    public static PendingRemeasurementRollupEngine defaultPendingRemeasurementRollupEngine() {
        return new PendingRemeasurementRollupEngine(
                new ArrayList<>(List.of(
                        new TieredPendingRemeasurementRollupAdjuster(
                                new ArrayList<>(List.of(4324.0, 6799.0, 8503.0)),
                                new ArrayList<>(List.of(0.99, 1.03, 1.13))),
                        new PendingRemeasurementRollupDurationMinutesOffsetAdjuster(1.46),
                        new RoundingPendingRemeasurementRollupAdjuster(0.1))),
                new ArrayList<>(),
                5.0,
                33014.5);
    }
}
