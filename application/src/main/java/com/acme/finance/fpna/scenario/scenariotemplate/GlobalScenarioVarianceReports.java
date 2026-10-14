package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalScenarioVarianceReports {
    private GlobalScenarioVarianceReports() {}

    public static GlobalScenarioVarianceReport buildGlobalScenarioVarianceReport(String title, List<GlobalScenarioVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalScenarioVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalScenarioVarianceReport(title, totals, counts, clock.now());
    }
}
