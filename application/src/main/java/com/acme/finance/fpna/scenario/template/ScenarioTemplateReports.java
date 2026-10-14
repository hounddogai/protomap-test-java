package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioTemplateReports {
    private ScenarioTemplateReports() {}

    public static ScenarioTemplateReport buildScenarioTemplateReport(String title, List<ScenarioTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScenarioTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScenarioTemplateReport(title, totals, counts, clock.now());
    }
}
