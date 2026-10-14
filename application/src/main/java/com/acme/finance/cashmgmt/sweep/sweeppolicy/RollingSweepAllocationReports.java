package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingSweepAllocationReports {
    private RollingSweepAllocationReports() {}

    public static RollingSweepAllocationReport buildRollingSweepAllocationReport(String title, List<RollingSweepAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingSweepAllocation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingSweepAllocationReport(title, totals, counts, clock.now());
    }
}
