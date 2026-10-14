package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackDistributionVarianceReports {
    private FallbackDistributionVarianceReports() {}

    public static FallbackDistributionVarianceReport buildFallbackDistributionVarianceReport(String title, List<FallbackDistributionVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackDistributionVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackDistributionVarianceReport(title, totals, counts, clock.now());
    }
}
