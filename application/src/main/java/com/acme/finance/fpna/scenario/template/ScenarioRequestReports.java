package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioRequestReports {
    private ScenarioRequestReports() {}

    public static ScenarioRequestReport buildScenarioRequestReport(String title, List<ScenarioRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScenarioRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScenarioRequestReport(title, totals, counts, clock.now());
    }
}
