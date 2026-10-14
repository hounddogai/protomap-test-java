package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationMappingReports {
    private PerformanceObligationMappingReports() {}

    public static PerformanceObligationMappingReport buildPerformanceObligationMappingReport(String title, List<PerformanceObligationMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationMappingReport(title, totals, counts, clock.now());
    }
}
