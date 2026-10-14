package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPaymentScheduleBatchReports {
    private BatchedPaymentScheduleBatchReports() {}

    public static BatchedPaymentScheduleBatchReport buildBatchedPaymentScheduleBatchReport(String title, List<BatchedPaymentScheduleBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedPaymentScheduleBatch item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedPaymentScheduleBatchReport(title, totals, counts, clock.now());
    }
}
