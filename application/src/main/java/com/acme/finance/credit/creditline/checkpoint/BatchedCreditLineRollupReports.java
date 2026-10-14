package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCreditLineRollupReports {
    private BatchedCreditLineRollupReports() {}

    public static BatchedCreditLineRollupReport buildBatchedCreditLineRollupReport(String title, List<BatchedCreditLineRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedCreditLineRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedCreditLineRollupReport(title, totals, counts, clock.now());
    }
}
