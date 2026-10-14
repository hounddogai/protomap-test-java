package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionBundleReports {
    private DistributionBundleReports() {}

    public static DistributionBundleReport buildDistributionBundleReport(String title, List<DistributionBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionBundleReport(title, totals, counts, clock.now());
    }
}
