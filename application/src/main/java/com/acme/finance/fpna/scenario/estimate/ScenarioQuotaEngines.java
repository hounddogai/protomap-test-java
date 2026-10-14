package com.acme.finance.fpna.scenario.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioQuotaEngines {
    private ScenarioQuotaEngines() {}

    public static ScenarioQuotaEngine defaultScenarioQuotaEngine() {
        return new ScenarioQuotaEngine(
                new ArrayList<>(List.of(
                        new PercentScenarioQuotaAdjuster(-15.3),
                        new CountryScenarioQuotaAdjuster(new HashMap<>(Map.of("retail", 0.85))),
                        new RoundingScenarioQuotaAdjuster(5.0),
                        new MinimumScenarioQuotaAdjuster(48.2),
                        new CapScenarioQuotaAdjuster(7313.0))),
                new ArrayList<>(),
                3.9,
                39573.3);
    }
}
