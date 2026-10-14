package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseBaselineReports {
    private LeaseBaselineReports() {}

    public static LeaseBaselineReport buildLeaseBaselineReport(String title, List<LeaseBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LeaseBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LeaseBaselineReport(title, totals, counts, clock.now());
    }
}
