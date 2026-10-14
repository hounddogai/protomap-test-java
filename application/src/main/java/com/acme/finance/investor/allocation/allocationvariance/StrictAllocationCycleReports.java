package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAllocationCycleReports {
    private StrictAllocationCycleReports() {}

    public static StrictAllocationCycleReport buildStrictAllocationCycleReport(String title, List<StrictAllocationCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictAllocationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictAllocationCycleReport(title, totals, counts, clock.now());
    }
}
