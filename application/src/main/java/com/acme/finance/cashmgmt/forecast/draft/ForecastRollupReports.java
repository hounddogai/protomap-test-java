package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastRollupReports {
    private ForecastRollupReports() {}

    public static ForecastRollupReport buildForecastRollupReport(String title, List<ForecastRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ForecastRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ForecastRollupReport(title, totals, counts, clock.now());
    }
}
