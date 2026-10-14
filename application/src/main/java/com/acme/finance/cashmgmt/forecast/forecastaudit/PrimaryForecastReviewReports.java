package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryForecastReviewReports {
    private PrimaryForecastReviewReports() {}

    public static PrimaryForecastReviewReport buildPrimaryForecastReviewReport(String title, List<PrimaryForecastReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryForecastReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryForecastReviewReport(title, totals, counts, clock.now());
    }
}
