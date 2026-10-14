package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingConsolidationAllocationReports {
    private PendingConsolidationAllocationReports() {}

    public static PendingConsolidationAllocationReport buildPendingConsolidationAllocationReport(String title, List<PendingConsolidationAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingConsolidationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingConsolidationAllocationReport(title, totals, counts, clock.now());
    }
}
