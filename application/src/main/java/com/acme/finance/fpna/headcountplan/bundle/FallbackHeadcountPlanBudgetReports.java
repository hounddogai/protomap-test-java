package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackHeadcountPlanBudgetReports {
    private FallbackHeadcountPlanBudgetReports() {}

    public static FallbackHeadcountPlanBudgetReport buildFallbackHeadcountPlanBudgetReport(String title, List<FallbackHeadcountPlanBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackHeadcountPlanBudget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackHeadcountPlanBudgetReport(title, totals, counts, clock.now());
    }
}
