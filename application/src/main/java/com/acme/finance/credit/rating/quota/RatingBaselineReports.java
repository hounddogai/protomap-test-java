package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingBaselineReports {
    private RatingBaselineReports() {}

    public static RatingBaselineReport buildRatingBaselineReport(String title, List<RatingBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingBaseline item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingBaselineReport(title, totals, counts, clock.now());
    }
}
