package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingRatingMetricReports {
    private PendingRatingMetricReports() {}

    public static PendingRatingMetricReport buildPendingRatingMetricReport(String title, List<PendingRatingMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingRatingMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingRatingMetricReport(title, totals, counts, clock.now());
    }
}
