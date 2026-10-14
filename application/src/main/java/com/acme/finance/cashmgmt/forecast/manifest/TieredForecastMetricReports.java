package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredForecastMetricReports {
    private TieredForecastMetricReports() {}

    public static TieredForecastMetricReport buildTieredForecastMetricReport(String title, List<TieredForecastMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredForecastMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredForecastMetricReport(title, totals, counts, clock.now());
    }
}
