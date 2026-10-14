package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDistributionSummaryReports {
    private StrictDistributionSummaryReports() {}

    public static StrictDistributionSummaryReport buildStrictDistributionSummaryReport(String title, List<StrictDistributionSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictDistributionSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictDistributionSummaryReport(title, totals, counts, clock.now());
    }
}
