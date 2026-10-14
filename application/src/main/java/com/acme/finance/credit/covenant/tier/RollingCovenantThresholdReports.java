package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingCovenantThresholdReports {
    private RollingCovenantThresholdReports() {}

    public static RollingCovenantThresholdReport buildRollingCovenantThresholdReport(String title, List<RollingCovenantThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingCovenantThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingCovenantThresholdReport(title, totals, counts, clock.now());
    }
}
