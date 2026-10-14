package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualAllocationLedgerReports {
    private ManualAllocationLedgerReports() {}

    public static ManualAllocationLedgerReport buildManualAllocationLedgerReport(String title, List<ManualAllocationLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualAllocationLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualAllocationLedgerReport(title, totals, counts, clock.now());
    }
}
