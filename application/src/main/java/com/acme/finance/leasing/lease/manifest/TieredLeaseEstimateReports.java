package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredLeaseEstimateReports {
    private TieredLeaseEstimateReports() {}

    public static TieredLeaseEstimateReport buildTieredLeaseEstimateReport(String title, List<TieredLeaseEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredLeaseEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredLeaseEstimateReport(title, totals, counts, clock.now());
    }
}
