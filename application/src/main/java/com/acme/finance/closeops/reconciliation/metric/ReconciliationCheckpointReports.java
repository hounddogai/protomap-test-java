package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationCheckpointReports {
    private ReconciliationCheckpointReports() {}

    public static ReconciliationCheckpointReport buildReconciliationCheckpointReport(String title, List<ReconciliationCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationCheckpointReport(title, totals, counts, clock.now());
    }
}
