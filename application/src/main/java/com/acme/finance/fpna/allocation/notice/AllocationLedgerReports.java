package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationLedgerReports {
    private AllocationLedgerReports() {}

    public static AllocationLedgerReport buildAllocationLedgerReport(String title, List<AllocationLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationLedgerReport(title, totals, counts, clock.now());
    }
}
