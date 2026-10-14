package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveRatingPlanReports {
    private AdaptiveRatingPlanReports() {}

    public static AdaptiveRatingPlanReport buildAdaptiveRatingPlanReport(String title, List<AdaptiveRatingPlan> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveRatingPlan item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveRatingPlanReport(title, totals, counts, clock.now());
    }
}
