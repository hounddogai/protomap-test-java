package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepCycleEngines {
    private SweepCycleEngines() {}

    public static SweepCycleEngine defaultSweepCycleEngine() {
        return new SweepCycleEngine(
                new ArrayList<>(List.of(
                        new PercentSweepCycleAdjuster(-14.8),
                        new LocaleSweepCycleAdjuster(new HashMap<>(Map.of("west", 0.96))),
                        new SweepCycleExpiresAtOffsetAdjuster(1.51),
                        new RoundingSweepCycleAdjuster(0.05))),
                new ArrayList<>(),
                1.5,
                54926.7);
    }
}
