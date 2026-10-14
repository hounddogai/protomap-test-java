package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalAllocationBundleReports {
    private SeasonalAllocationBundleReports() {}

    public static SeasonalAllocationBundleReport buildSeasonalAllocationBundleReport(String title, List<SeasonalAllocationBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalAllocationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalAllocationBundleReport(title, totals, counts, clock.now());
    }
}
