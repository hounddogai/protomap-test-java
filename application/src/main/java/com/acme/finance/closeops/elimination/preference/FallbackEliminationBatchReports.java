package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackEliminationBatchReports {
    private FallbackEliminationBatchReports() {}

    public static FallbackEliminationBatchReport buildFallbackEliminationBatchReport(String title, List<FallbackEliminationBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackEliminationBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackEliminationBatchReport(title, totals, counts, clock.now());
    }
}
