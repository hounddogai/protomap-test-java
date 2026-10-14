package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalPoolMilestoneReports {
    private GlobalPoolMilestoneReports() {}

    public static GlobalPoolMilestoneReport buildGlobalPoolMilestoneReport(String title, List<GlobalPoolMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalPoolMilestone item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalPoolMilestoneReport(title, totals, counts, clock.now());
    }
}
