package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingProfileReports {
    private RatingProfileReports() {}

    public static RatingProfileReport buildRatingProfileReport(String title, List<RatingProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingProfileReport(title, totals, counts, clock.now());
    }
}
