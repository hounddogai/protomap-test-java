package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachTemplateReports {
    private PolicyBreachTemplateReports() {}

    public static PolicyBreachTemplateReport buildPolicyBreachTemplateReport(String title, List<PolicyBreachTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PolicyBreachTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PolicyBreachTemplateReport(title, totals, counts, clock.now());
    }
}
