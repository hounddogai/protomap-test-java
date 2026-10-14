package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedScenarioPlanEngines {
    private WeightedScenarioPlanEngines() {}

    public static WeightedScenarioPlanEngine defaultWeightedScenarioPlanEngine(Registry flags) {
        return new WeightedScenarioPlanEngine(
                new ArrayList<>(List.of(
                        new TitleWeightedScenarioPlanAdjuster(new HashMap<>(Map.of("retail", 0.71))),
                        new FlaggedWeightedScenarioPlanAdjuster(flags, "weighted-scenario-plan-seasonal", -8.0),
                        new WeightedScenarioPlanFxRateOffsetAdjuster(1.9),
                        new RoundingWeightedScenarioPlanAdjuster(0.1))),
                new ArrayList<>(),
                3.5,
                55476.8);
    }
}
