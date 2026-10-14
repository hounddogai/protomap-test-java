package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PaymentScheduleWindowReports {
    private PaymentScheduleWindowReports() {}

    public static PaymentScheduleWindowReport buildPaymentScheduleWindowReport(String title, List<PaymentScheduleWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PaymentScheduleWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PaymentScheduleWindowReport(title, totals, counts, clock.now());
    }
}
