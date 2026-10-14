package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationAssignmentReports {
    private AllocationAssignmentReports() {}

    public static AllocationAssignmentReport buildAllocationAssignmentReport(String title, List<AllocationAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationAssignmentReport(title, totals, counts, clock.now());
    }
}
