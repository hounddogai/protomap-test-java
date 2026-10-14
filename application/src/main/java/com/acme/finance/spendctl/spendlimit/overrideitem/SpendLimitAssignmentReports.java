package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitAssignmentReports {
    private SpendLimitAssignmentReports() {}

    public static SpendLimitAssignmentReport buildSpendLimitAssignmentReport(String title, List<SpendLimitAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SpendLimitAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SpendLimitAssignmentReport(title, totals, counts, clock.now());
    }
}
