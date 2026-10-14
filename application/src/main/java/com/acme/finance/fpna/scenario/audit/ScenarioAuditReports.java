package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScenarioAuditReports {
    private ScenarioAuditReports() {}

    public static ScenarioAuditReport buildScenarioAuditReport(String title, List<ScenarioAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScenarioAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScenarioAuditReport(title, totals, counts, clock.now());
    }
}
