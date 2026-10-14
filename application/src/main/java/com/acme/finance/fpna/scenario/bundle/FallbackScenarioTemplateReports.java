package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackScenarioTemplateReports {
    private FallbackScenarioTemplateReports() {}

    public static FallbackScenarioTemplateReport buildFallbackScenarioTemplateReport(String title, List<FallbackScenarioTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackScenarioTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackScenarioTemplateReport(title, totals, counts, clock.now());
    }
}
