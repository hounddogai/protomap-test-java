package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingMappingReports {
    private RatingMappingReports() {}

    public static RatingMappingReport buildRatingMappingReport(String title, List<RatingMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingMappingReport(title, totals, counts, clock.now());
    }
}
