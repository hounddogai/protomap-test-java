package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingRemeasurementCheckpointEngines {
    private RollingRemeasurementCheckpointEngines() {}

    public static RollingRemeasurementCheckpointEngine defaultRollingRemeasurementCheckpointEngine(Registry flags) {
        return new RollingRemeasurementCheckpointEngine(
                new ArrayList<>(List.of(
                        new CapRollingRemeasurementCheckpointAdjuster(5482.0),
                        new FlaggedRollingRemeasurementCheckpointAdjuster(
                                flags,
                                "rolling-remeasurement-checkpoint-pending",
                                1.0),
                        new MinimumRollingRemeasurementCheckpointAdjuster(9.3),
                        new RollingRemeasurementCheckpointMaximumOffsetAdjuster(0.85),
                        new RoundingRollingRemeasurementCheckpointAdjuster(5.0))),
                new ArrayList<>(),
                1.9,
                41069.0);
    }
}
