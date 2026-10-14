package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedAllocationEstimateReports {
    private WeightedAllocationEstimateReports() {}

    public static WeightedAllocationEstimateReport buildWeightedAllocationEstimateReport(String title, List<WeightedAllocationEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedAllocationEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedAllocationEstimateReport(title, totals, counts, clock.now());
    }
}
