package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionItemReports {
    private PlanVersionItemReports() {}

    public static PlanVersionItemReport buildPlanVersionItemReport(String title, List<PlanVersionItem> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionItem item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionItemReport(title, totals, counts, clock.now());
    }
}
