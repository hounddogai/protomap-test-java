package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionMappingReports {
    private DistributionMappingReports() {}

    public static DistributionMappingReport buildDistributionMappingReport(String title, List<DistributionMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionMappingReport(title, totals, counts, clock.now());
    }
}
