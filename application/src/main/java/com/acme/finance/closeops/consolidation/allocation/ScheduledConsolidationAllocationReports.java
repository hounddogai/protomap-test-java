package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledConsolidationAllocationReports {
    private ScheduledConsolidationAllocationReports() {}

    public static ScheduledConsolidationAllocationReport buildScheduledConsolidationAllocationReport(String title, List<ScheduledConsolidationAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledConsolidationAllocation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledConsolidationAllocationReport(title, totals, counts, clock.now());
    }
}
