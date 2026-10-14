package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SweepCheckpointEngines {
    private SweepCheckpointEngines() {}

    public static SweepCheckpointEngine defaultSweepCheckpointEngine(Registry flags) {
        return new SweepCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentSweepCheckpointAdjuster(3.8),
                        new SweepCheckpointPrincipalOffsetAdjuster(0.63),
                        new FlaggedSweepCheckpointAdjuster(flags, "sweep-checkpoint-strict", 6.0))),
                new ArrayList<>(),
                0.0,
                58313.8);
    }
}
