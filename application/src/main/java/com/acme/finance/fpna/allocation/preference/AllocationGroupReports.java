package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationGroupReports {
    private AllocationGroupReports() {}

    public static AllocationGroupReport buildAllocationGroupReport(String title, List<AllocationGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationGroupReport(title, totals, counts, clock.now());
    }
}
