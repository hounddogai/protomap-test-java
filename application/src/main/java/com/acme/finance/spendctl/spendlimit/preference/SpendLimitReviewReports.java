package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitReviewReports {
    private SpendLimitReviewReports() {}

    public static SpendLimitReviewReport buildSpendLimitReviewReport(String title, List<SpendLimitReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SpendLimitReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SpendLimitReviewReport(title, totals, counts, clock.now());
    }
}
