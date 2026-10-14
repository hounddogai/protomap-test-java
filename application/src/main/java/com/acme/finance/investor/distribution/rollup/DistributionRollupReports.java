package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionRollupReports {
    private DistributionRollupReports() {}

    public static DistributionRollupReport buildDistributionRollupReport(String title, List<DistributionRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionRollupReport(title, totals, counts, clock.now());
    }
}
