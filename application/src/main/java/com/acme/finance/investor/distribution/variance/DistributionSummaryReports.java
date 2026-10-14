package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionSummaryReports {
    private DistributionSummaryReports() {}

    public static DistributionSummaryReport buildDistributionSummaryReport(String title, List<DistributionSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionSummaryReport(title, totals, counts, clock.now());
    }
}
