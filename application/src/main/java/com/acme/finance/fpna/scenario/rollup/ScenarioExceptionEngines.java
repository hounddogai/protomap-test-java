package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioExceptionEngines {
    private ScenarioExceptionEngines() {}

    public static ScenarioExceptionEngine defaultScenarioExceptionEngine(Registry flags) {
        return new ScenarioExceptionEngine(
                new ArrayList<>(List.of(
                        new CapScenarioExceptionAdjuster(34147.0),
                        new FlaggedScenarioExceptionAdjuster(flags, "scenario-exception-tiered", 9.7),
                        new TitleScenarioExceptionAdjuster(new HashMap<>(Map.of("east", 0.8))),
                        new PercentScenarioExceptionAdjuster(7.8),
                        new TieredScenarioExceptionAdjuster(
                                new ArrayList<>(List.of(187.0, 5894.0)),
                                new ArrayList<>(List.of(0.97, 0.99))),
                        new ScenarioExceptionPrincipalOffsetAdjuster(0.24))),
                new ArrayList<>(),
                3.9,
                44334.1);
    }
}
