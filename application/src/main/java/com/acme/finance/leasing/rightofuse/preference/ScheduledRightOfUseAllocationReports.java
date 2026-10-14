package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledRightOfUseAllocationReports {
    private ScheduledRightOfUseAllocationReports() {}

    public static ScheduledRightOfUseAllocationReport buildScheduledRightOfUseAllocationReport(String title, List<ScheduledRightOfUseAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledRightOfUseAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledRightOfUseAllocationReport(title, totals, counts, clock.now());
    }
}
