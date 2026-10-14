package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPolicyBreachSummaryReports {
    private WeightedPolicyBreachSummaryReports() {}

    public static WeightedPolicyBreachSummaryReport buildWeightedPolicyBreachSummaryReport(String title, List<WeightedPolicyBreachSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedPolicyBreachSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedPolicyBreachSummaryReport(title, totals, counts, clock.now());
    }
}
