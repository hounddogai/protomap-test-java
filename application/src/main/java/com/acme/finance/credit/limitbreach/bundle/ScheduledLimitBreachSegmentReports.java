package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledLimitBreachSegmentReports {
    private ScheduledLimitBreachSegmentReports() {}

    public static ScheduledLimitBreachSegmentReport buildScheduledLimitBreachSegmentReport(String title, List<ScheduledLimitBreachSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledLimitBreachSegment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledLimitBreachSegmentReport(title, totals, counts, clock.now());
    }
}
