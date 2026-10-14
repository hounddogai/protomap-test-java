package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolBaselineReports {
    private PoolBaselineReports() {}

    public static PoolBaselineReport buildPoolBaselineReport(String title, List<PoolBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PoolBaseline item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PoolBaselineReport(title, totals, counts, clock.now());
    }
}
