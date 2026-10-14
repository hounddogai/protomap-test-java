package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualScenarioScheduleReports {
    private ManualScenarioScheduleReports() {}

    public static ManualScenarioScheduleReport buildManualScenarioScheduleReport(String title, List<ManualScenarioSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualScenarioSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualScenarioScheduleReport(title, totals, counts, clock.now());
    }
}
