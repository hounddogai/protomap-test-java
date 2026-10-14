package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledDistributionForecastReports {
    private ScheduledDistributionForecastReports() {}

    public static ScheduledDistributionForecastReport buildScheduledDistributionForecastReport(String title, List<ScheduledDistributionForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledDistributionForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledDistributionForecastReport(title, totals, counts, clock.now());
    }
}
