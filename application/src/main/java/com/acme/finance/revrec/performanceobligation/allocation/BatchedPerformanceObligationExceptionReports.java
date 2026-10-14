package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPerformanceObligationExceptionReports {
    private BatchedPerformanceObligationExceptionReports() {}

    public static BatchedPerformanceObligationExceptionReport buildBatchedPerformanceObligationExceptionReport(String title, List<BatchedPerformanceObligationException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedPerformanceObligationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedPerformanceObligationExceptionReport(title, totals, counts, clock.now());
    }
}
