package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachMilestoneReports {
    private LimitBreachMilestoneReports() {}

    public static LimitBreachMilestoneReport buildLimitBreachMilestoneReport(String title, List<LimitBreachMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachMilestoneReport(title, totals, counts, clock.now());
    }
}
