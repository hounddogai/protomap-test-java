package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPoolMetricReports {
    private SeasonalPoolMetricReports() {}

    public static SeasonalPoolMetricReport buildSeasonalPoolMetricReport(String title, List<SeasonalPoolMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalPoolMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalPoolMetricReport(title, totals, counts, clock.now());
    }
}
