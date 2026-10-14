package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolThresholdReports {
    private PoolThresholdReports() {}

    public static PoolThresholdReport buildPoolThresholdReport(String title, List<PoolThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PoolThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PoolThresholdReport(title, totals, counts, clock.now());
    }
}
