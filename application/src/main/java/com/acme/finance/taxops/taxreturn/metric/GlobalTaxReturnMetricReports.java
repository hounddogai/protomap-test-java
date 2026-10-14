package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalTaxReturnMetricReports {
    private GlobalTaxReturnMetricReports() {}

    public static GlobalTaxReturnMetricReport buildGlobalTaxReturnMetricReport(String title, List<GlobalTaxReturnMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalTaxReturnMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalTaxReturnMetricReport(title, totals, counts, clock.now());
    }
}
