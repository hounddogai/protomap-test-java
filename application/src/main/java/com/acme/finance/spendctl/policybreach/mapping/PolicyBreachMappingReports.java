package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachMappingReports {
    private PolicyBreachMappingReports() {}

    public static PolicyBreachMappingReport buildPolicyBreachMappingReport(String title, List<PolicyBreachMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PolicyBreachMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PolicyBreachMappingReport(title, totals, counts, clock.now());
    }
}
