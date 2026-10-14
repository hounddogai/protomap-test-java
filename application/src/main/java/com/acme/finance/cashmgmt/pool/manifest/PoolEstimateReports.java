package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolEstimateReports {
    private PoolEstimateReports() {}

    public static PoolEstimateReport buildPoolEstimateReport(String title, List<PoolEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PoolEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PoolEstimateReport(title, totals, counts, clock.now());
    }
}
