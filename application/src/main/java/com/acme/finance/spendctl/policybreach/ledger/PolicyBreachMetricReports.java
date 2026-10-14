package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PolicyBreachMetricReports {
    private PolicyBreachMetricReports() {}

    public static PolicyBreachMetricReport buildPolicyBreachMetricReport(String title, List<PolicyBreachMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PolicyBreachMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PolicyBreachMetricReport(title, totals, counts, clock.now());
    }
}
