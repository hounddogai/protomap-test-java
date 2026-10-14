package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictTaxReturnReviewReports {
    private StrictTaxReturnReviewReports() {}

    public static StrictTaxReturnReviewReport buildStrictTaxReturnReviewReport(String title, List<StrictTaxReturnReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictTaxReturnReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictTaxReturnReviewReport(title, totals, counts, clock.now());
    }
}
