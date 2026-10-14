package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationSnapshotReports {
    private ConsolidationSnapshotReports() {}

    public static ConsolidationSnapshotReport buildConsolidationSnapshotReport(String title, List<ConsolidationSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ConsolidationSnapshot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ConsolidationSnapshotReport(title, totals, counts, clock.now());
    }
}
