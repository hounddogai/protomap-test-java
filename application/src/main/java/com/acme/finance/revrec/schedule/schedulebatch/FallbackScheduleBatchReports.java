package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackScheduleBatchReports {
    private FallbackScheduleBatchReports() {}

    public static FallbackScheduleBatchReport buildFallbackScheduleBatchReport(String title, List<FallbackScheduleBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackScheduleBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackScheduleBatchReport(title, totals, counts, clock.now());
    }
}
