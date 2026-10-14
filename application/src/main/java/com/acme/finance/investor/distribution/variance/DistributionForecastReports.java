package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionForecastReports {
    private DistributionForecastReports() {}

    public static DistributionForecastReport buildDistributionForecastReport(String title, List<DistributionForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionForecastReport(title, totals, counts, clock.now());
    }
}
