package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedRemeasurementCheckpointEngines {
    private CappedRemeasurementCheckpointEngines() {}

    public static CappedRemeasurementCheckpointEngine defaultCappedRemeasurementCheckpointEngine(Registry flags) {
        return new CappedRemeasurementCheckpointEngine(
                new ArrayList<>(List.of(
                        new CappedRemeasurementCheckpointMinimumOffsetAdjuster(0.4),
                        new FlaggedCappedRemeasurementCheckpointAdjuster(flags, "capped-remeasurement-checkpoint-strict", 8.5),
                        new MinimumCappedRemeasurementCheckpointAdjuster(14.8))),
                new ArrayList<>(),
                0.6,
                75062.4);
    }
}
