package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPaymentScheduleRequestReports {
    private BatchedPaymentScheduleRequestReports() {}

    public static BatchedPaymentScheduleRequestReport buildBatchedPaymentScheduleRequestReport(String title, List<BatchedPaymentScheduleRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedPaymentScheduleRequest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedPaymentScheduleRequestReport(title, totals, counts, clock.now());
    }
}
