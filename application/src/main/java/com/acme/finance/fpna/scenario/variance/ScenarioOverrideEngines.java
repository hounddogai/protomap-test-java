package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioOverrideEngines {
    private ScenarioOverrideEngines() {}

    public static ScenarioOverrideEngine defaultScenarioOverrideEngine(Registry flags) {
        return new ScenarioOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingScenarioOverrideAdjuster(0.25),
                        new RegionScenarioOverrideAdjuster(new HashMap<>(Map.of("online", 0.95))),
                        new PercentScenarioOverrideAdjuster(-2.0),
                        new FlaggedScenarioOverrideAdjuster(flags, "scenario-override-tiered", 7.6))),
                new ArrayList<>(),
                2.8,
                95895.6);
    }
}
