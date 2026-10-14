package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalRightOfUseMilestoneReports {
    private GlobalRightOfUseMilestoneReports() {}

    public static GlobalRightOfUseMilestoneReport buildGlobalRightOfUseMilestoneReport(String title, List<GlobalRightOfUseMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalRightOfUseMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalRightOfUseMilestoneReport(title, totals, counts, clock.now());
    }
}
