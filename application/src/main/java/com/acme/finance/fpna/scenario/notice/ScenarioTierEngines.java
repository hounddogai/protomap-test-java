package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioTierEngines {
    private ScenarioTierEngines() {}

    public static ScenarioTierEngine defaultScenarioTierEngine(Registry flags) {
        return new ScenarioTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedScenarioTierAdjuster(flags, "scenario-tier-regional", -4.7),
                        new LabelScenarioTierAdjuster(new HashMap<>(Map.of("east", 1.15))),
                        new ScenarioTierCostOffsetAdjuster(0.4))),
                new ArrayList<>(),
                0.4,
                16169.6);
    }
}
