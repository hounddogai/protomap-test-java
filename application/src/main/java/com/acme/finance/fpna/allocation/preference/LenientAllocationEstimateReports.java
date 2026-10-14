package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientAllocationEstimateReports {
    private LenientAllocationEstimateReports() {}

    public static LenientAllocationEstimateReport buildLenientAllocationEstimateReport(String title, List<LenientAllocationEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientAllocationEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientAllocationEstimateReport(title, totals, counts, clock.now());
    }
}
