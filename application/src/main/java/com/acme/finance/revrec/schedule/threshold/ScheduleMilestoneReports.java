package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleMilestoneReports {
    private ScheduleMilestoneReports() {}

    public static ScheduleMilestoneReport buildScheduleMilestoneReport(String title, List<ScheduleMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduleMilestone item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduleMilestoneReport(title, totals, counts, clock.now());
    }
}
