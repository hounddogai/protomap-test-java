package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPolicyBreachAssignmentReports {
    private WeightedPolicyBreachAssignmentReports() {}

    public static WeightedPolicyBreachAssignmentReport buildWeightedPolicyBreachAssignmentReport(String title, List<WeightedPolicyBreachAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedPolicyBreachAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedPolicyBreachAssignmentReport(title, totals, counts, clock.now());
    }
}
