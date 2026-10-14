package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitAllocationReports {
    private SpendLimitAllocationReports() {}

    public static SpendLimitAllocationReport buildSpendLimitAllocationReport(String title, List<SpendLimitAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SpendLimitAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SpendLimitAllocationReport(title, totals, counts, clock.now());
    }
}
