package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepProfileReports {
    private SweepProfileReports() {}

    public static SweepProfileReport buildSweepProfileReport(String title, List<SweepProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SweepProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SweepProfileReport(title, totals, counts, clock.now());
    }
}
