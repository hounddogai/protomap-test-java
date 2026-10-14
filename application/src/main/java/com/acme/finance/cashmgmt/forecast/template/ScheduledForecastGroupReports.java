package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledForecastGroupReports {
    private ScheduledForecastGroupReports() {}

    public static ScheduledForecastGroupReport buildScheduledForecastGroupReport(String title, List<ScheduledForecastGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledForecastGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledForecastGroupReport(title, totals, counts, clock.now());
    }
}
