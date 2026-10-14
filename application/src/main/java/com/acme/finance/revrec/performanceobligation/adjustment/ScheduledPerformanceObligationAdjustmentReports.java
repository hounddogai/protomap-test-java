package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPerformanceObligationAdjustmentReports {
    private ScheduledPerformanceObligationAdjustmentReports() {}

    public static ScheduledPerformanceObligationAdjustmentReport buildScheduledPerformanceObligationAdjustmentReport(String title, List<ScheduledPerformanceObligationAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledPerformanceObligationAdjustment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledPerformanceObligationAdjustmentReport(title, totals, counts, clock.now());
    }
}
