package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioOverrideReports {
    private ScenarioOverrideReports() {}

    public static ScenarioOverrideReport buildScenarioOverrideReport(String title, List<ScenarioOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScenarioOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScenarioOverrideReport(title, totals, counts, clock.now());
    }
}
