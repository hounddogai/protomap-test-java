package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPaymentScheduleRollupReports {
    private TieredPaymentScheduleRollupReports() {}

    public static TieredPaymentScheduleRollupReport buildTieredPaymentScheduleRollupReport(String title, List<TieredPaymentScheduleRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredPaymentScheduleRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredPaymentScheduleRollupReport(title, totals, counts, clock.now());
    }
}
