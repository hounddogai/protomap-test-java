package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseForecastReports {
    private PeriodCloseForecastReports() {}

    public static PeriodCloseForecastReport buildPeriodCloseForecastReport(String title, List<PeriodCloseForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseForecastReport(title, totals, counts, clock.now());
    }
}
