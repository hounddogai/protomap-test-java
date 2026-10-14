package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedDriverTierReports {
    private WeightedDriverTierReports() {}

    public static WeightedDriverTierReport buildWeightedDriverTierReport(String title, List<WeightedDriverTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedDriverTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedDriverTierReport(title, totals, counts, clock.now());
    }
}
