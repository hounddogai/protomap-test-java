package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationOverrideReports {
    private PerformanceObligationOverrideReports() {}

    public static PerformanceObligationOverrideReport buildPerformanceObligationOverrideReport(String title, List<PerformanceObligationOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationOverrideReport(title, totals, counts, clock.now());
    }
}
