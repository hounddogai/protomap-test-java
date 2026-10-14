package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultDistributionOverrideReports {
    private DefaultDistributionOverrideReports() {}

    public static DefaultDistributionOverrideReport buildDefaultDistributionOverrideReport(String title, List<DefaultDistributionOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultDistributionOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultDistributionOverrideReport(title, totals, counts, clock.now());
    }
}
