package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPerformanceObligationSegmentReports {
    private SeasonalPerformanceObligationSegmentReports() {}

    public static SeasonalPerformanceObligationSegmentReport buildSeasonalPerformanceObligationSegmentReport(String title, List<SeasonalPerformanceObligationSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalPerformanceObligationSegment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalPerformanceObligationSegmentReport(title, totals, counts, clock.now());
    }
}
