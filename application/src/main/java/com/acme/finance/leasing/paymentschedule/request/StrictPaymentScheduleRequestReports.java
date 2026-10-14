package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictPaymentScheduleRequestReports {
    private StrictPaymentScheduleRequestReports() {}

    public static StrictPaymentScheduleRequestReport buildStrictPaymentScheduleRequestReport(String title, List<StrictPaymentScheduleRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictPaymentScheduleRequest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictPaymentScheduleRequestReport(title, totals, counts, clock.now());
    }
}
