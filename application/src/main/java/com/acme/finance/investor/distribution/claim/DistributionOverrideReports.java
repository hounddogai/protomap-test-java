package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionOverrideReports {
    private DistributionOverrideReports() {}

    public static DistributionOverrideReport buildDistributionOverrideReport(String title, List<DistributionOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionOverrideReport(title, totals, counts, clock.now());
    }
}
