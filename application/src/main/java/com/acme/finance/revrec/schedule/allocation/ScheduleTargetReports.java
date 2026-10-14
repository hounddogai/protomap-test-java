package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleTargetReports {
    private ScheduleTargetReports() {}

    public static ScheduleTargetReport buildScheduleTargetReport(String title, List<ScheduleTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduleTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduleTargetReport(title, totals, counts, clock.now());
    }
}
