package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPoolThresholdReports {
    private LenientPoolThresholdReports() {}

    public static LenientPoolThresholdReport buildLenientPoolThresholdReport(String title, List<LenientPoolThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientPoolThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientPoolThresholdReport(title, totals, counts, clock.now());
    }
}
