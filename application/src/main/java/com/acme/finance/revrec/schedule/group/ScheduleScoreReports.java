package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleScoreReports {
    private ScheduleScoreReports() {}

    public static ScheduleScoreReport buildScheduleScoreReport(String title, List<ScheduleScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduleScore item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduleScoreReport(title, totals, counts, clock.now());
    }
}
