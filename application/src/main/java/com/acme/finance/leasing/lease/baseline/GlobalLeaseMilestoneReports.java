package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalLeaseMilestoneReports {
    private GlobalLeaseMilestoneReports() {}

    public static GlobalLeaseMilestoneReport buildGlobalLeaseMilestoneReport(String title, List<GlobalLeaseMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalLeaseMilestone item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalLeaseMilestoneReport(title, totals, counts, clock.now());
    }
}
