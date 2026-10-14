package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedPolicyBreachMetricReports {
    private CappedPolicyBreachMetricReports() {}

    public static CappedPolicyBreachMetricReport buildCappedPolicyBreachMetricReport(String title, List<CappedPolicyBreachMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedPolicyBreachMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedPolicyBreachMetricReport(title, totals, counts, clock.now());
    }
}
