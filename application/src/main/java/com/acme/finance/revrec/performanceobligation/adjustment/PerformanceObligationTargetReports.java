package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationTargetReports {
    private PerformanceObligationTargetReports() {}

    public static PerformanceObligationTargetReport buildPerformanceObligationTargetReport(String title, List<PerformanceObligationTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationTargetReport(title, totals, counts, clock.now());
    }
}
