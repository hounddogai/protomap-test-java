package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationPreferenceReports {
    private PerformanceObligationPreferenceReports() {}

    public static PerformanceObligationPreferenceReport buildPerformanceObligationPreferenceReport(String title, List<PerformanceObligationPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationPreferenceReport(title, totals, counts, clock.now());
    }
}
