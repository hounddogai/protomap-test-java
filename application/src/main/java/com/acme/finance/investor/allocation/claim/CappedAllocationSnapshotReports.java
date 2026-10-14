package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedAllocationSnapshotReports {
    private CappedAllocationSnapshotReports() {}

    public static CappedAllocationSnapshotReport buildCappedAllocationSnapshotReport(String title, List<CappedAllocationSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedAllocationSnapshot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedAllocationSnapshotReport(title, totals, counts, clock.now());
    }
}
