package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionAllocationReports {
    private PlanVersionAllocationReports() {}

    public static PlanVersionAllocationReport buildPlanVersionAllocationReport(String title, List<PlanVersionAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionAllocationReport(title, totals, counts, clock.now());
    }
}
