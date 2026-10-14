package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationReviewReports {
    private PerformanceObligationReviewReports() {}

    public static PerformanceObligationReviewReport buildPerformanceObligationReviewReport(String title, List<PerformanceObligationReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationReviewReport(title, totals, counts, clock.now());
    }
}
