package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredSweepCycleEngines {
    private TieredSweepCycleEngines() {}

    public static TieredSweepCycleEngine defaultTieredSweepCycleEngine(Registry flags) {
        return new TieredSweepCycleEngine(
                new ArrayList<>(List.of(
                        new CapTieredSweepCycleAdjuster(32159.0),
                        new RoundingTieredSweepCycleAdjuster(0.05),
                        new MinimumTieredSweepCycleAdjuster(11.1),
                        new FlaggedTieredSweepCycleAdjuster(flags, "tiered-sweep-cycle-rolling", 2.9),
                        new NameTieredSweepCycleAdjuster(new HashMap<>(Map.of("online", 1.4))))),
                new ArrayList<>(),
                0.7,
                91307.9);
    }
}
