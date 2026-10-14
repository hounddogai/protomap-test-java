package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionAssignmentReports {
    private DistributionAssignmentReports() {}

    public static DistributionAssignmentReport buildDistributionAssignmentReport(String title, List<DistributionAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DistributionAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DistributionAssignmentReport(title, totals, counts, clock.now());
    }
}
