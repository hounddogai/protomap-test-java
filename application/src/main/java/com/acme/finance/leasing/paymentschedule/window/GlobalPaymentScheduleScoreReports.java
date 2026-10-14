package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalPaymentScheduleScoreReports {
    private GlobalPaymentScheduleScoreReports() {}

    public static GlobalPaymentScheduleScoreReport buildGlobalPaymentScheduleScoreReport(String title, List<GlobalPaymentScheduleScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalPaymentScheduleScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalPaymentScheduleScoreReport(title, totals, counts, clock.now());
    }
}
