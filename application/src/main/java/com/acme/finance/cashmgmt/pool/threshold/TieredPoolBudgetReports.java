package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPoolBudgetReports {
    private TieredPoolBudgetReports() {}

    public static TieredPoolBudgetReport buildTieredPoolBudgetReport(String title, List<TieredPoolBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredPoolBudget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredPoolBudgetReport(title, totals, counts, clock.now());
    }
}
