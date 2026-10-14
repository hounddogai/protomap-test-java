package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveNavReviewReports {
    private AdaptiveNavReviewReports() {}

    public static AdaptiveNavReviewReport buildAdaptiveNavReviewReport(String title, List<AdaptiveNavReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveNavReview item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveNavReviewReport(title, totals, counts, clock.now());
    }
}
