package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionReviewReports {
    private PlanVersionReviewReports() {}

    public static PlanVersionReviewReport buildPlanVersionReviewReport(String title, List<PlanVersionReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionReviewReport(title, totals, counts, clock.now());
    }
}
