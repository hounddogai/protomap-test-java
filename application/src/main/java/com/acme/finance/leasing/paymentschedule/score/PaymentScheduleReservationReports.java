package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleReservationReports {
    private PaymentScheduleReservationReports() {}

    public static PaymentScheduleReservationReport buildPaymentScheduleReservationReport(String title, List<PaymentScheduleReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PaymentScheduleReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PaymentScheduleReservationReport(title, totals, counts, clock.now());
    }
}
