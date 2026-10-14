package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachBaselineReports {
    private LimitBreachBaselineReports() {}

    public static LimitBreachBaselineReport buildLimitBreachBaselineReport(String title, List<LimitBreachBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachBaselineReport(title, totals, counts, clock.now());
    }
}
