package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachWindowReports {
    private PolicyBreachWindowReports() {}

    public static PolicyBreachWindowReport buildPolicyBreachWindowReport(String title, List<PolicyBreachWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PolicyBreachWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PolicyBreachWindowReport(title, totals, counts, clock.now());
    }
}
