package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationQuotaReports {
    private PerformanceObligationQuotaReports() {}

    public static PerformanceObligationQuotaReport buildPerformanceObligationQuotaReport(String title, List<PerformanceObligationQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationQuota item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationQuotaReport(title, totals, counts, clock.now());
    }
}
