package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepPlanEngines {
    private SweepPlanEngines() {}

    public static SweepPlanEngine defaultSweepPlanEngine(Registry flags) {
        return new SweepPlanEngine(
                new ArrayList<>(List.of(
                        new FlaggedSweepPlanAdjuster(flags, "sweep-plan-rolling", -5.3),
                        new SweepPlanCostOffsetAdjuster(0.28),
                        new PercentSweepPlanAdjuster(-14.0),
                        new NameSweepPlanAdjuster(new HashMap<>(Map.of("north", 1.27, "central", 1.01))))),
                new ArrayList<>(),
                1.4,
                45001.4);
    }
}
