package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptivePerformanceObligationPolicyReports {
    private AdaptivePerformanceObligationPolicyReports() {}

    public static AdaptivePerformanceObligationPolicyReport buildAdaptivePerformanceObligationPolicyReport(String title, List<AdaptivePerformanceObligationPolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptivePerformanceObligationPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptivePerformanceObligationPolicyReport(title, totals, counts, clock.now());
    }
}
