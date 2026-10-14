package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachAssignmentReports {
    private PolicyBreachAssignmentReports() {}

    public static PolicyBreachAssignmentReport buildPolicyBreachAssignmentReport(String title, List<PolicyBreachAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PolicyBreachAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PolicyBreachAssignmentReport(title, totals, counts, clock.now());
    }
}
