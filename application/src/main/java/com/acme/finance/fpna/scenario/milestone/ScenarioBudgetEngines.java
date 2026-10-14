package com.acme.finance.fpna.scenario.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioBudgetEngines {
    private ScenarioBudgetEngines() {}

    public static ScenarioBudgetEngine defaultScenarioBudgetEngine() {
        return new ScenarioBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentScenarioBudgetAdjuster(-21.7),
                        new MinimumScenarioBudgetAdjuster(19.5),
                        new RoundingScenarioBudgetAdjuster(0.1),
                        new ScenarioBudgetApprovalLimitOffsetAdjuster(1.81),
                        new CountryScenarioBudgetAdjuster(new HashMap<>(Map.of("retail", 0.81))))),
                new ArrayList<>(),
                1.8,
                89540.0);
    }
}
