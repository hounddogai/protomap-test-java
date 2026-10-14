package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleRecordReports {
    private PaymentScheduleRecordReports() {}

    public static PaymentScheduleRecordReport buildPaymentScheduleRecordReport(String title, List<PaymentScheduleRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PaymentScheduleRecord item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PaymentScheduleRecordReport(title, totals, counts, clock.now());
    }
}
