package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledDistributionReviewReports {
    private ScheduledDistributionReviewReports() {}

    public static ScheduledDistributionReviewReport buildScheduledDistributionReviewReport(String title, List<ScheduledDistributionReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledDistributionReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledDistributionReviewReport(title, totals, counts, clock.now());
    }
}
