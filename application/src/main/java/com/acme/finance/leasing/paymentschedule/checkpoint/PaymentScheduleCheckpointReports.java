package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleCheckpointReports {
    private PaymentScheduleCheckpointReports() {}

    public static PaymentScheduleCheckpointReport buildPaymentScheduleCheckpointReport(String title, List<PaymentScheduleCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PaymentScheduleCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PaymentScheduleCheckpointReport(title, totals, counts, clock.now());
    }
}
