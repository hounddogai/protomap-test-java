package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAccrualSummaryReports {
    private StrictAccrualSummaryReports() {}

    public static StrictAccrualSummaryReport buildStrictAccrualSummaryReport(String title, List<StrictAccrualSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictAccrualSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictAccrualSummaryReport(title, totals, counts, clock.now());
    }
}
