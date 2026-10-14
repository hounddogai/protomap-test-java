package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepBudgetEngines {
    private SweepBudgetEngines() {}

    public static SweepBudgetEngine defaultSweepBudgetEngine(Registry flags) {
        return new SweepBudgetEngine(
                new ArrayList<>(List.of(
                        new FlaggedSweepBudgetAdjuster(flags, "sweep-budget-capped", 1.6),
                        new SourceSweepBudgetAdjuster(new HashMap<>(Map.of("central", 0.71, "east", 1.0))),
                        new MinimumSweepBudgetAdjuster(46.6),
                        new SweepBudgetFloorValueOffsetAdjuster(1.06),
                        new RoundingSweepBudgetAdjuster(0.5),
                        new TieredSweepBudgetAdjuster(
                                new ArrayList<>(List.of(6106.0, 8479.0, 8664.0)),
                                new ArrayList<>(List.of(1.07, 1.05, 1.18))))),
                new ArrayList<>(),
                2.1,
                67935.9);
    }
}
