package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementCheckpointEngines {
    private RemeasurementCheckpointEngines() {}

    public static RemeasurementCheckpointEngine defaultRemeasurementCheckpointEngine(Registry flags) {
        return new RemeasurementCheckpointEngine(
                new ArrayList<>(List.of(
                        new MinimumRemeasurementCheckpointAdjuster(35.3),
                        new TieredRemeasurementCheckpointAdjuster(
                                new ArrayList<>(List.of(85.0, 1179.0, 9733.0)),
                                new ArrayList<>(List.of(1.18, 1.11, 0.83))),
                        new FlaggedRemeasurementCheckpointAdjuster(flags, "remeasurement-checkpoint-default", -6.6),
                        new RemeasurementCheckpointAttemptsOffsetAdjuster(0.14),
                        new PercentRemeasurementCheckpointAdjuster(17.1))),
                new ArrayList<>(),
                4.5,
                71107.2);
    }
}
