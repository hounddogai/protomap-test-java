package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleMetricReports {
    private ScheduleMetricReports() {}

    public static ScheduleMetricReport buildScheduleMetricReport(String title, List<ScheduleMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduleMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduleMetricReport(title, totals, counts, clock.now());
    }
}
