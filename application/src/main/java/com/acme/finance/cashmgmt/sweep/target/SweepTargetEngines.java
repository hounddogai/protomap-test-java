package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SweepTargetEngines {
    private SweepTargetEngines() {}

    public static SweepTargetEngine defaultSweepTargetEngine(Registry flags) {
        return new SweepTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumSweepTargetAdjuster(43.8),
                        new FlaggedSweepTargetAdjuster(flags, "sweep-target-global", 6.9),
                        new SweepTargetFloorValueOffsetAdjuster(0.19))),
                new ArrayList<>(),
                1.2,
                60758.6);
    }
}
