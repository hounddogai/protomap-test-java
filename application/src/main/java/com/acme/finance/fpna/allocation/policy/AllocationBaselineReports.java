package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationBaselineReports {
    private AllocationBaselineReports() {}

    public static AllocationBaselineReport buildAllocationBaselineReport(String title, List<AllocationBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationBaselineReport(title, totals, counts, clock.now());
    }
}
