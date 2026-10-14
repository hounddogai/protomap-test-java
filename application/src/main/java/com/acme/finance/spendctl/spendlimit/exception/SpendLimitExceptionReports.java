package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitExceptionReports {
    private SpendLimitExceptionReports() {}

    public static SpendLimitExceptionReport buildSpendLimitExceptionReport(String title, List<SpendLimitException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SpendLimitException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SpendLimitExceptionReport(title, totals, counts, clock.now());
    }
}
