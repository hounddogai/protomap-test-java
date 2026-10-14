package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledScenarioSummaryReports {
    private ScheduledScenarioSummaryReports() {}

    public static ScheduledScenarioSummaryReport buildScheduledScenarioSummaryReport(String title, List<ScheduledScenarioSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledScenarioSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledScenarioSummaryReport(title, totals, counts, clock.now());
    }
}
