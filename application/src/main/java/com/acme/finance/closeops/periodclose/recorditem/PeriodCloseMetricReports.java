package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseMetricReports {
    private PeriodCloseMetricReports() {}

    public static PeriodCloseMetricReport buildPeriodCloseMetricReport(String title, List<PeriodCloseMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseMetricReport(title, totals, counts, clock.now());
    }
}
