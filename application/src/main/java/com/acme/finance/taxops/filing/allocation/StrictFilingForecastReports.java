package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictFilingForecastReports {
    private StrictFilingForecastReports() {}

    public static StrictFilingForecastReport buildStrictFilingForecastReport(String title, List<StrictFilingForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictFilingForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictFilingForecastReport(title, totals, counts, clock.now());
    }
}
