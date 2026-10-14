package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyScenarioRequestEngines {
    private LegacyScenarioRequestEngines() {}

    public static LegacyScenarioRequestEngine defaultLegacyScenarioRequestEngine() {
        return new LegacyScenarioRequestEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyScenarioRequestAdjuster(20.4),
                        new RoundingLegacyScenarioRequestAdjuster(0.1),
                        new LegacyScenarioRequestPrincipalOffsetAdjuster(0.94),
                        new CapLegacyScenarioRequestAdjuster(17804.0),
                        new MinimumLegacyScenarioRequestAdjuster(49.5),
                        new UnitLegacyScenarioRequestAdjuster(new HashMap<>(Map.of("west", 0.9, "south", 1.02, "central", 1.1))))),
                new ArrayList<>(),
                3.5,
                49620.2);
    }
}
