package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioTargetEngines {
    private ScenarioTargetEngines() {}

    public static ScenarioTargetEngine defaultScenarioTargetEngine(Registry flags) {
        return new ScenarioTargetEngine(
                new ArrayList<>(List.of(
                        new CapScenarioTargetAdjuster(26615.0),
                        new RoundingScenarioTargetAdjuster(0.05),
                        new SourceScenarioTargetAdjuster(new HashMap<>(Map.of("east", 1.22, "south", 0.8))),
                        new FlaggedScenarioTargetAdjuster(flags, "scenario-target-tiered", 1.9),
                        new MinimumScenarioTargetAdjuster(42.8),
                        new PercentScenarioTargetAdjuster(-8.3))),
                new ArrayList<>(),
                3.3,
                77751.1);
    }
}
