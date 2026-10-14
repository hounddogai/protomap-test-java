package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingForecastReports {
    private RatingForecastReports() {}

    public static RatingForecastReport buildRatingForecastReport(String title, List<RatingForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RatingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RatingForecastReport(title, totals, counts, clock.now());
    }
}
