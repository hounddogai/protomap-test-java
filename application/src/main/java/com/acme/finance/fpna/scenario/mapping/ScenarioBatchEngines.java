package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioBatchEngines {
    private ScenarioBatchEngines() {}

    public static ScenarioBatchEngine defaultScenarioBatchEngine(Registry flags) {
        return new ScenarioBatchEngine(
                new ArrayList<>(List.of(
                        new MinimumScenarioBatchAdjuster(25.8),
                        new FlaggedScenarioBatchAdjuster(flags, "scenario-batch-fallback", -5.3),
                        new TieredScenarioBatchAdjuster(
                                new ArrayList<>(List.of(19.0, 1200.0, 3575.0, 5443.0)),
                                new ArrayList<>(List.of(0.9, 1.01, 1.02, 1.12))),
                        new ScenarioBatchCapacityOffsetAdjuster(1.69))),
                new ArrayList<>(),
                1.8,
                10258.8);
    }
}
