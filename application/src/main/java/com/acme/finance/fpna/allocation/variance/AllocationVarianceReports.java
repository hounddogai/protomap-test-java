package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationVarianceReports {
    private AllocationVarianceReports() {}

    public static AllocationVarianceReport buildAllocationVarianceReport(String title, List<AllocationVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationVarianceReport(title, totals, counts, clock.now());
    }
}
