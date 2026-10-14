package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedPerformanceObligationTierReports {
    private CappedPerformanceObligationTierReports() {}

    public static CappedPerformanceObligationTierReport buildCappedPerformanceObligationTierReport(String title, List<CappedPerformanceObligationTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedPerformanceObligationTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedPerformanceObligationTierReport(title, totals, counts, clock.now());
    }
}
