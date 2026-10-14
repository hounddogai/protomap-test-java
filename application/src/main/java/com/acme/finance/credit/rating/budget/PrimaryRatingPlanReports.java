package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRatingPlanReports {
    private PrimaryRatingPlanReports() {}

    public static PrimaryRatingPlanReport buildPrimaryRatingPlanReport(String title, List<PrimaryRatingPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryRatingPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryRatingPlanReport(title, totals, counts, clock.now());
    }
}
