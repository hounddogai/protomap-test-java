package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachAssignmentReports {
    private LimitBreachAssignmentReports() {}

    public static LimitBreachAssignmentReport buildLimitBreachAssignmentReport(String title, List<LimitBreachAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachAssignmentReport(title, totals, counts, clock.now());
    }
}
