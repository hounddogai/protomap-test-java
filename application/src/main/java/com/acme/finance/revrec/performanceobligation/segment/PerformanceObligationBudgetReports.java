package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationBudgetReports {
    private PerformanceObligationBudgetReports() {}

    public static PerformanceObligationBudgetReport buildPerformanceObligationBudgetReport(String title, List<PerformanceObligationBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationBudget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationBudgetReport(title, totals, counts, clock.now());
    }
}
