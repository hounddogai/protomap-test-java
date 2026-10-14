package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepQuotaReports {
    private SweepQuotaReports() {}

    public static SweepQuotaReport buildSweepQuotaReport(String title, List<SweepQuota> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SweepQuota item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SweepQuotaReport(title, totals, counts, clock.now());
    }
}
