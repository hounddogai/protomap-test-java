package com.acme.finance.closeops.periodclose.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPeriodCloseTemplateReports {
    private SeasonalPeriodCloseTemplateReports() {}

    public static SeasonalPeriodCloseTemplateReport buildSeasonalPeriodCloseTemplateReport(String title, List<SeasonalPeriodCloseTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalPeriodCloseTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalPeriodCloseTemplateReport(title, totals, counts, clock.now());
    }
}
