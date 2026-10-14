package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingStatutoryReturnSummaryReports {
    private RollingStatutoryReturnSummaryReports() {}

    public static RollingStatutoryReturnSummaryReport buildRollingStatutoryReturnSummaryReport(String title, List<RollingStatutoryReturnSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingStatutoryReturnSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingStatutoryReturnSummaryReport(title, totals, counts, clock.now());
    }
}
