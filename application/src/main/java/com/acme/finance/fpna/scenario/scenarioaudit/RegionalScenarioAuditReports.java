package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalScenarioAuditReports {
    private RegionalScenarioAuditReports() {}

    public static RegionalScenarioAuditReport buildRegionalScenarioAuditReport(String title, List<RegionalScenarioAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalScenarioAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalScenarioAuditReport(title, totals, counts, clock.now());
    }
}
