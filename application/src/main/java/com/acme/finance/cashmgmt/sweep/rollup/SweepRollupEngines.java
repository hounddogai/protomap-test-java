package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepRollupEngines {
    private SweepRollupEngines() {}

    public static SweepRollupEngine defaultSweepRollupEngine(Registry flags) {
        return new SweepRollupEngine(
                new ArrayList<>(List.of(
                        new RegionSweepRollupAdjuster(new HashMap<>(Map.of("east", 1.1, "north", 1.04, "retail", 1.15))),
                        new MinimumSweepRollupAdjuster(32.8),
                        new FlaggedSweepRollupAdjuster(flags, "sweep-rollup-lenient", -4.6),
                        new PercentSweepRollupAdjuster(-10.0),
                        new RoundingSweepRollupAdjuster(0.25),
                        new CapSweepRollupAdjuster(23337.0))),
                new ArrayList<>(),
                0.0,
                8037.7);
    }
}
