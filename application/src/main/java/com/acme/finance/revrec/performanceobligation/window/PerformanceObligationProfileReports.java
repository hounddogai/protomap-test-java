package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationProfileReports {
    private PerformanceObligationProfileReports() {}

    public static PerformanceObligationProfileReport buildPerformanceObligationProfileReport(String title, List<PerformanceObligationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationProfileReport(title, totals, counts, clock.now());
    }
}
