package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverTierReports {
    private DriverTierReports() {}

    public static DriverTierReport buildDriverTierReport(String title, List<DriverTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DriverTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DriverTierReport(title, totals, counts, clock.now());
    }
}
