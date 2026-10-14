package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationMetricReports {
    private PerformanceObligationMetricReports() {}

    public static PerformanceObligationMetricReport buildPerformanceObligationMetricReport(String title, List<PerformanceObligationMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationMetricReport(title, totals, counts, clock.now());
    }
}
