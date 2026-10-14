package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingForecastReports {
    private FilingForecastReports() {}

    public static FilingForecastReport buildFilingForecastReport(String title, List<FilingForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FilingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FilingForecastReport(title, totals, counts, clock.now());
    }
}
