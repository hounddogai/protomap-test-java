package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPolicyBreachRecordReports {
    private BatchedPolicyBreachRecordReports() {}

    public static BatchedPolicyBreachRecordReport buildBatchedPolicyBreachRecordReport(String title, List<BatchedPolicyBreachRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedPolicyBreachRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedPolicyBreachRecordReport(title, totals, counts, clock.now());
    }
}
