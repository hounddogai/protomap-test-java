package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalForecastReports {
    private RenewalForecastReports() {}

    public static RenewalForecastReport buildRenewalForecastReport(String title, List<RenewalForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RenewalForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RenewalForecastReport(title, totals, counts, clock.now());
    }
}
