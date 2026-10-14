package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioPlanEngines {
    private ScenarioPlanEngines() {}

    public static ScenarioPlanEngine defaultScenarioPlanEngine(Registry flags) {
        return new ScenarioPlanEngine(
                new ArrayList<>(List.of(
                        new RoundingScenarioPlanAdjuster(5.0),
                        new CapScenarioPlanAdjuster(6716.0),
                        new MinimumScenarioPlanAdjuster(42.6),
                        new FlaggedScenarioPlanAdjuster(flags, "scenario-plan-batched", 3.3),
                        new PercentScenarioPlanAdjuster(22.3),
                        new CountryScenarioPlanAdjuster(new HashMap<>(Map.of("online", 0.89, "retail", 0.79, "north", 1.14))))),
                new ArrayList<>(),
                0.9,
                70973.0);
    }
}
