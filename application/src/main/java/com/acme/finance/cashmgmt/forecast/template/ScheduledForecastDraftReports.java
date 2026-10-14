package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledForecastDraftReports {
    private ScheduledForecastDraftReports() {}

    public static ScheduledForecastDraftReport buildScheduledForecastDraftReport(String title, List<ScheduledForecastDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledForecastDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledForecastDraftReport(title, totals, counts, clock.now());
    }
}
