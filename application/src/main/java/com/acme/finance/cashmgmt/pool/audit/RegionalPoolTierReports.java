package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalPoolTierReports {
    private RegionalPoolTierReports() {}

    public static RegionalPoolTierReport buildRegionalPoolTierReport(String title, List<RegionalPoolTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalPoolTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalPoolTierReport(title, totals, counts, clock.now());
    }
}
