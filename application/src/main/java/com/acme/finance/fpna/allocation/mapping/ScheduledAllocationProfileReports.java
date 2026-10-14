package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledAllocationProfileReports {
    private ScheduledAllocationProfileReports() {}

    public static ScheduledAllocationProfileReport buildScheduledAllocationProfileReport(String title, List<ScheduledAllocationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledAllocationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledAllocationProfileReport(title, totals, counts, clock.now());
    }
}
