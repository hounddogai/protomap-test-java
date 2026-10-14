package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseBudgetReports {
    private LeaseBudgetReports() {}

    public static LeaseBudgetReport buildLeaseBudgetReport(String title, List<LeaseBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LeaseBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LeaseBudgetReport(title, totals, counts, clock.now());
    }
}
