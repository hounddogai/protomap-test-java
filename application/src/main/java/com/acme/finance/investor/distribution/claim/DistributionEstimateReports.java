package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionEstimateReports {
    private DistributionEstimateReports() {}

    public static DistributionEstimateReport buildDistributionEstimateReport(String title, List<DistributionEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionEstimateReport(title, totals, counts, clock.now());
    }
}
