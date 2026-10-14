package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SchedulePolicyReports {
    private SchedulePolicyReports() {}

    public static SchedulePolicyReport buildSchedulePolicyReport(String title, List<SchedulePolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SchedulePolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SchedulePolicyReport(title, totals, counts, clock.now());
    }
}
