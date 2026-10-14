package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationTargetReports {
    private AllocationTargetReports() {}

    public static AllocationTargetReport buildAllocationTargetReport(String title, List<AllocationTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationTarget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationTargetReport(title, totals, counts, clock.now());
    }
}
