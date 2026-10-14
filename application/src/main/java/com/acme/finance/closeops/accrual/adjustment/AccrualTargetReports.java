package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualTargetReports {
    private AccrualTargetReports() {}

    public static AccrualTargetReport buildAccrualTargetReport(String title, List<AccrualTarget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualTarget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualTargetReport(title, totals, counts, clock.now());
    }
}
