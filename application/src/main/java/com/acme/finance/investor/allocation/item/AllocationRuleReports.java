package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationRuleReports {
    private AllocationRuleReports() {}

    public static AllocationRuleReport buildAllocationRuleReport(String title, List<AllocationRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationRule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationRuleReport(title, totals, counts, clock.now());
    }
}
