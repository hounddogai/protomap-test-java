package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepVarianceReports {
    private SweepVarianceReports() {}

    public static SweepVarianceReport buildSweepVarianceReport(String title, List<SweepVariance> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SweepVariance item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SweepVarianceReport(title, totals, counts, clock.now());
    }
}
