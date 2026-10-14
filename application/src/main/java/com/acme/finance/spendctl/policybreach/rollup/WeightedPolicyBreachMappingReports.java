package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPolicyBreachMappingReports {
    private WeightedPolicyBreachMappingReports() {}

    public static WeightedPolicyBreachMappingReport buildWeightedPolicyBreachMappingReport(String title, List<WeightedPolicyBreachMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedPolicyBreachMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedPolicyBreachMappingReport(title, totals, counts, clock.now());
    }
}
