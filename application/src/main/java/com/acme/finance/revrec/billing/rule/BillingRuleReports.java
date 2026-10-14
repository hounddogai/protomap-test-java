package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingRuleReports {
    private BillingRuleReports() {}

    public static BillingRuleReport buildBillingRuleReport(String title, List<BillingRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BillingRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BillingRuleReport(title, totals, counts, clock.now());
    }
}
