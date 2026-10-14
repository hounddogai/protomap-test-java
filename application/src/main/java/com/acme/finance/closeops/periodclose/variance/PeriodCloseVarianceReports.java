package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseVarianceReports {
    private PeriodCloseVarianceReports() {}

    public static PeriodCloseVarianceReport buildPeriodCloseVarianceReport(String title, List<PeriodCloseVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseVarianceReport(title, totals, counts, clock.now());
    }
}
