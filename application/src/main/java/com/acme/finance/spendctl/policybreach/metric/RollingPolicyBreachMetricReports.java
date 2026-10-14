package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingPolicyBreachMetricReports {
    private RollingPolicyBreachMetricReports() {}

    public static RollingPolicyBreachMetricReport buildRollingPolicyBreachMetricReport(String title, List<RollingPolicyBreachMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingPolicyBreachMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingPolicyBreachMetricReport(title, totals, counts, clock.now());
    }
}
