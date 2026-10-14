package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedReconciliationRequestReports {
    private BatchedReconciliationRequestReports() {}

    public static BatchedReconciliationRequestReport buildBatchedReconciliationRequestReport(String title, List<BatchedReconciliationRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedReconciliationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedReconciliationRequestReport(title, totals, counts, clock.now());
    }
}
