package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingRightOfUseMilestoneReports {
    private RollingRightOfUseMilestoneReports() {}

    public static RollingRightOfUseMilestoneReport buildRollingRightOfUseMilestoneReport(String title, List<RollingRightOfUseMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingRightOfUseMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingRightOfUseMilestoneReport(title, totals, counts, clock.now());
    }
}
