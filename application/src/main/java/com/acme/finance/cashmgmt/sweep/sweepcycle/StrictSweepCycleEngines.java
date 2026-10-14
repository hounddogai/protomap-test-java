package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictSweepCycleEngines {
    private StrictSweepCycleEngines() {}

    public static StrictSweepCycleEngine defaultStrictSweepCycleEngine(Registry flags) {
        return new StrictSweepCycleEngine(
                new ArrayList<>(List.of(
                        new StrictSweepCycleWindowDaysOffsetAdjuster(1.42),
                        new CategoryStrictSweepCycleAdjuster(new HashMap<>(Map.of("online", 1.38, "north", 1.18, "west", 0.77))),
                        new FlaggedStrictSweepCycleAdjuster(flags, "strict-sweep-cycle-regional", -4.9),
                        new TieredStrictSweepCycleAdjuster(
                                new ArrayList<>(List.of(1064.0, 9412.0)),
                                new ArrayList<>(List.of(0.97, 1.11))),
                        new CapStrictSweepCycleAdjuster(18947.0))),
                new ArrayList<>(),
                4.7,
                26150.5);
    }
}
