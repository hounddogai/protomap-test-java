package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictPeriodCloseBatchReports {
    private StrictPeriodCloseBatchReports() {}

    public static StrictPeriodCloseBatchReport buildStrictPeriodCloseBatchReport(String title, List<StrictPeriodCloseBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictPeriodCloseBatch item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictPeriodCloseBatchReport(title, totals, counts, clock.now());
    }
}
