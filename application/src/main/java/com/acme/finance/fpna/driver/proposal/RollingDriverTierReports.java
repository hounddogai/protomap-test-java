package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingDriverTierReports {
    private RollingDriverTierReports() {}

    public static RollingDriverTierReport buildRollingDriverTierReport(String title, List<RollingDriverTier> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingDriverTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingDriverTierReport(title, totals, counts, clock.now());
    }
}
