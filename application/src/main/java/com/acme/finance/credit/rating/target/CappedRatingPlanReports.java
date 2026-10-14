package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedRatingPlanReports {
    private CappedRatingPlanReports() {}

    public static CappedRatingPlanReport buildCappedRatingPlanReport(String title, List<CappedRatingPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedRatingPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedRatingPlanReport(title, totals, counts, clock.now());
    }
}
