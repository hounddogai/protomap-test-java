package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingMetricReports {
    private RatingMetricReports() {}

    public static RatingMetricReport buildRatingMetricReport(String title, List<RatingMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingMetricReport(title, totals, counts, clock.now());
    }
}
