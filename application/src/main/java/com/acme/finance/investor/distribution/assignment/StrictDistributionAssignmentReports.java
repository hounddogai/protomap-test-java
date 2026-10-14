package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDistributionAssignmentReports {
    private StrictDistributionAssignmentReports() {}

    public static StrictDistributionAssignmentReport buildStrictDistributionAssignmentReport(String title, List<StrictDistributionAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictDistributionAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictDistributionAssignmentReport(title, totals, counts, clock.now());
    }
}
