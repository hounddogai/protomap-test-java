package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPolicyBreachRuleReports {
    private ScheduledPolicyBreachRuleReports() {}

    public static ScheduledPolicyBreachRuleReport buildScheduledPolicyBreachRuleReport(String title, List<ScheduledPolicyBreachRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledPolicyBreachRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledPolicyBreachRuleReport(title, totals, counts, clock.now());
    }
}
