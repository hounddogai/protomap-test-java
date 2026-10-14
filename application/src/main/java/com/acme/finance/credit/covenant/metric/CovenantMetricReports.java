package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantMetricReports {
    private CovenantMetricReports() {}

    public static CovenantMetricReport buildCovenantMetricReport(String title, List<CovenantMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CovenantMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CovenantMetricReport(title, totals, counts, clock.now());
    }
}
