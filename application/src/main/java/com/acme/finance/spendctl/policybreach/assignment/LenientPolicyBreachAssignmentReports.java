package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPolicyBreachAssignmentReports {
    private LenientPolicyBreachAssignmentReports() {}

    public static LenientPolicyBreachAssignmentReport buildLenientPolicyBreachAssignmentReport(String title, List<LenientPolicyBreachAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientPolicyBreachAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientPolicyBreachAssignmentReport(title, totals, counts, clock.now());
    }
}
