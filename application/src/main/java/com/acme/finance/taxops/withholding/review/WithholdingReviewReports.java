package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingReviewReports {
    private WithholdingReviewReports() {}

    public static WithholdingReviewReport buildWithholdingReviewReport(String title, List<WithholdingReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WithholdingReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WithholdingReviewReport(title, totals, counts, clock.now());
    }
}
