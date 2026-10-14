package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalSweepSlotReports {
    private GlobalSweepSlotReports() {}

    public static GlobalSweepSlotReport buildGlobalSweepSlotReport(String title, List<GlobalSweepSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalSweepSlot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalSweepSlotReport(title, totals, counts, clock.now());
    }
}
