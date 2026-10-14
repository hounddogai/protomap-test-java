package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationTierReports {
    private AllocationTierReports() {}

    public static AllocationTierReport buildAllocationTierReport(String title, List<AllocationTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationTierReport(title, totals, counts, clock.now());
    }
}
