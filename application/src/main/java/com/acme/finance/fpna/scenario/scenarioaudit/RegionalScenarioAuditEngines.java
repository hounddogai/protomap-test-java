package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalScenarioAuditEngines {
    private RegionalScenarioAuditEngines() {}

    public static RegionalScenarioAuditEngine defaultRegionalScenarioAuditEngine() {
        return new RegionalScenarioAuditEngine(
                new ArrayList<>(List.of(
                        new CapRegionalScenarioAuditAdjuster(10432.0),
                        new MinimumRegionalScenarioAuditAdjuster(19.9),
                        new PercentRegionalScenarioAuditAdjuster(14.9),
                        new RegionalScenarioAuditScoreOffsetAdjuster(1.48),
                        new RoundingRegionalScenarioAuditAdjuster(0.1),
                        new CountryRegionalScenarioAuditAdjuster(new HashMap<>(Map.of("east", 1.1))))),
                new ArrayList<>(),
                0.5,
                95071.2);
    }
}
