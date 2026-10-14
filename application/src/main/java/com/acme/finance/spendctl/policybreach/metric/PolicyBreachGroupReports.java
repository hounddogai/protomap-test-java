package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachGroupReports {
    private PolicyBreachGroupReports() {}

    public static PolicyBreachGroupReport buildPolicyBreachGroupReport(String title, List<PolicyBreachGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PolicyBreachGroup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PolicyBreachGroupReport(title, totals, counts, clock.now());
    }
}
