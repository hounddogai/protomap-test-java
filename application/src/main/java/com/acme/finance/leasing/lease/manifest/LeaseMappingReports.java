package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseMappingReports {
    private LeaseMappingReports() {}

    public static LeaseMappingReport buildLeaseMappingReport(String title, List<LeaseMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LeaseMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LeaseMappingReport(title, totals, counts, clock.now());
    }
}
