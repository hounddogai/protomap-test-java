package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultScenarioWindowReports {
    private DefaultScenarioWindowReports() {}

    public static DefaultScenarioWindowReport buildDefaultScenarioWindowReport(String title, List<DefaultScenarioWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultScenarioWindow item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultScenarioWindowReport(title, totals, counts, clock.now());
    }
}
