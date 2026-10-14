package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCovenantMilestoneReports {
    private TieredCovenantMilestoneReports() {}

    public static TieredCovenantMilestoneReport buildTieredCovenantMilestoneReport(String title, List<TieredCovenantMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredCovenantMilestone item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredCovenantMilestoneReport(title, totals, counts, clock.now());
    }
}
