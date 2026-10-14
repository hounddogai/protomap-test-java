package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedReconciliationCycleReports {
    private BatchedReconciliationCycleReports() {}

    public static BatchedReconciliationCycleReport buildBatchedReconciliationCycleReport(String title, List<BatchedReconciliationCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedReconciliationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedReconciliationCycleReport(title, totals, counts, clock.now());
    }
}
