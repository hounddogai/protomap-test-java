package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackConsolidationTargetReports {
    private FallbackConsolidationTargetReports() {}

    public static FallbackConsolidationTargetReport buildFallbackConsolidationTargetReport(String title, List<FallbackConsolidationTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackConsolidationTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackConsolidationTargetReport(title, totals, counts, clock.now());
    }
}
