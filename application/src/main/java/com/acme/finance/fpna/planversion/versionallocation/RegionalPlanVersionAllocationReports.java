package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalPlanVersionAllocationReports {
    private RegionalPlanVersionAllocationReports() {}

    public static RegionalPlanVersionAllocationReport buildRegionalPlanVersionAllocationReport(String title, List<RegionalPlanVersionAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalPlanVersionAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalPlanVersionAllocationReport(title, totals, counts, clock.now());
    }
}
