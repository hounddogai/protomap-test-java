package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveScheduleForecastReports {
    private AdaptiveScheduleForecastReports() {}

    public static AdaptiveScheduleForecastReport buildAdaptiveScheduleForecastReport(String title, List<AdaptiveScheduleForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveScheduleForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveScheduleForecastReport(title, totals, counts, clock.now());
    }
}
