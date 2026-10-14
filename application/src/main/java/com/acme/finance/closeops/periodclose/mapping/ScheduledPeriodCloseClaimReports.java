package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPeriodCloseClaimReports {
    private ScheduledPeriodCloseClaimReports() {}

    public static ScheduledPeriodCloseClaimReport buildScheduledPeriodCloseClaimReport(String title, List<ScheduledPeriodCloseClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledPeriodCloseClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledPeriodCloseClaimReport(title, totals, counts, clock.now());
    }
}
