package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedScheduleLedgerReports {
    private BatchedScheduleLedgerReports() {}

    public static BatchedScheduleLedgerReport buildBatchedScheduleLedgerReport(String title, List<BatchedScheduleLedger> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedScheduleLedger item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedScheduleLedgerReport(title, totals, counts, clock.now());
    }
}
