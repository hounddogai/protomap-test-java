package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPerformanceObligationReviewReports {
    private TieredPerformanceObligationReviewReports() {}

    public static TieredPerformanceObligationReviewReport buildTieredPerformanceObligationReviewReport(String title, List<TieredPerformanceObligationReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredPerformanceObligationReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredPerformanceObligationReviewReport(title, totals, counts, clock.now());
    }
}
