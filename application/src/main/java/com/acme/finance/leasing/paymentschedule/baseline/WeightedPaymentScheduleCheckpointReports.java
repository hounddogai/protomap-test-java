package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPaymentScheduleCheckpointReports {
    private WeightedPaymentScheduleCheckpointReports() {}

    public static WeightedPaymentScheduleCheckpointReport buildWeightedPaymentScheduleCheckpointReport(String title, List<WeightedPaymentScheduleCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedPaymentScheduleCheckpoint item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedPaymentScheduleCheckpointReport(title, totals, counts, clock.now());
    }
}
