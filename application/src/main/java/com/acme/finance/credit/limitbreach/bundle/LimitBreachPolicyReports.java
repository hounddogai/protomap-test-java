package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachPolicyReports {
    private LimitBreachPolicyReports() {}

    public static LimitBreachPolicyReport buildLimitBreachPolicyReport(String title, List<LimitBreachPolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachPolicyReport(title, totals, counts, clock.now());
    }
}
