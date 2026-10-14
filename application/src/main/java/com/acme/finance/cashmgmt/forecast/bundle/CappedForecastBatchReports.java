package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedForecastBatchReports {
    private CappedForecastBatchReports() {}

    public static CappedForecastBatchReport buildCappedForecastBatchReport(String title, List<CappedForecastBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedForecastBatch item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedForecastBatchReport(title, totals, counts, clock.now());
    }
}
