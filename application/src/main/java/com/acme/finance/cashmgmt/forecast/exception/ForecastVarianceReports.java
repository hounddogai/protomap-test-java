package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastVarianceReports {
    private ForecastVarianceReports() {}

    public static ForecastVarianceReport buildForecastVarianceReport(String title, List<ForecastVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ForecastVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ForecastVarianceReport(title, totals, counts, clock.now());
    }
}
