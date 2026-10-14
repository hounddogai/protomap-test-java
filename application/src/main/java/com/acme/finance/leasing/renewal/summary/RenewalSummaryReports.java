package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalSummaryReports {
    private RenewalSummaryReports() {}

    public static RenewalSummaryReport buildRenewalSummaryReport(String title, List<RenewalSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RenewalSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RenewalSummaryReport(title, totals, counts, clock.now());
    }
}
