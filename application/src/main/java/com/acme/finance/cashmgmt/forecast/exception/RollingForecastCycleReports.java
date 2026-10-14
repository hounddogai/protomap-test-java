package com.acme.finance.cashmgmt.forecast.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingForecastCycleReports {
    private RollingForecastCycleReports() {}

    public static RollingForecastCycleReport buildRollingForecastCycleReport(String title, List<RollingForecastCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingForecastCycle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingForecastCycleReport(title, totals, counts, clock.now());
    }
}
