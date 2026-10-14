package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationEstimateReports {
    private AllocationEstimateReports() {}

    public static AllocationEstimateReport buildAllocationEstimateReport(String title, List<AllocationEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationEstimateReport(title, totals, counts, clock.now());
    }
}
