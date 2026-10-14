package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceReviewReports {
    private VarianceReviewReports() {}

    public static VarianceReviewReport buildVarianceReviewReport(String title, List<VarianceReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VarianceReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VarianceReviewReport(title, totals, counts, clock.now());
    }
}
