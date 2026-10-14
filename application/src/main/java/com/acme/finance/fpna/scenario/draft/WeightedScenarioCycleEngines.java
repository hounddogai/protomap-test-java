package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedScenarioCycleEngines {
    private WeightedScenarioCycleEngines() {}

    public static WeightedScenarioCycleEngine defaultWeightedScenarioCycleEngine(Registry flags) {
        return new WeightedScenarioCycleEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedScenarioCycleAdjuster(25.5),
                        new FlaggedWeightedScenarioCycleAdjuster(flags, "weighted-scenario-cycle-lenient", -0.6),
                        new WeightedScenarioCycleTenorDaysOffsetAdjuster(1.09),
                        new SourceWeightedScenarioCycleAdjuster(
                                new HashMap<>(Map.of("east", 1.05, "south", 1.12, "north", 0.82))))),
                new ArrayList<>(),
                1.3,
                24299.7);
    }
}
