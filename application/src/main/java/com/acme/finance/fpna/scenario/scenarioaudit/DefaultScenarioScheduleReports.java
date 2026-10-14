package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultScenarioScheduleReports {
    private DefaultScenarioScheduleReports() {}

    public static DefaultScenarioScheduleReport buildDefaultScenarioScheduleReport(String title, List<DefaultScenarioSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultScenarioSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultScenarioScheduleReport(title, totals, counts, clock.now());
    }
}
