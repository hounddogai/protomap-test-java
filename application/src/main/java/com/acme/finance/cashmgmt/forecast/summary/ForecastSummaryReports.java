package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastSummaryReports {
    private ForecastSummaryReports() {}

    public static ForecastSummaryReport buildForecastSummaryReport(String title, List<ForecastSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ForecastSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ForecastSummaryReport(title, totals, counts, clock.now());
    }
}
