package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioAdjustmentEngines {
    private ScenarioAdjustmentEngines() {}

    public static ScenarioAdjustmentEngine defaultScenarioAdjustmentEngine(Registry flags) {
        return new ScenarioAdjustmentEngine(
                new ArrayList<>(List.of(
                        new TieredScenarioAdjustmentAdjuster(
                                new ArrayList<>(List.of(1352.0, 7605.0, 8262.0)),
                                new ArrayList<>(List.of(0.83, 1.03, 0.91))),
                        new FlaggedScenarioAdjustmentAdjuster(flags, "scenario-adjustment-capped", 4.4),
                        new MinimumScenarioAdjustmentAdjuster(2.8),
                        new PercentScenarioAdjustmentAdjuster(14.3))),
                new ArrayList<>(),
                0.7,
                61319.2);
    }
}
