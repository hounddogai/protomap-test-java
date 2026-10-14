package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioCycleEngines {
    private ScenarioCycleEngines() {}

    public static ScenarioCycleEngine defaultScenarioCycleEngine() {
        return new ScenarioCycleEngine(
                new ArrayList<>(List.of(
                        new CapScenarioCycleAdjuster(33316.0),
                        new PercentScenarioCycleAdjuster(-5.1),
                        new MinimumScenarioCycleAdjuster(22.7))),
                new ArrayList<>(),
                1.4,
                54032.2);
    }
}
