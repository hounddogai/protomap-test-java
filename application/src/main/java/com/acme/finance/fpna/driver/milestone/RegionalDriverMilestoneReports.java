package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalDriverMilestoneReports {
    private RegionalDriverMilestoneReports() {}

    public static RegionalDriverMilestoneReport buildRegionalDriverMilestoneReport(String title, List<RegionalDriverMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalDriverMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalDriverMilestoneReport(title, totals, counts, clock.now());
    }
}
