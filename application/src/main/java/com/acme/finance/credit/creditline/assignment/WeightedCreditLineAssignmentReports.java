package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCreditLineAssignmentReports {
    private WeightedCreditLineAssignmentReports() {}

    public static WeightedCreditLineAssignmentReport buildWeightedCreditLineAssignmentReport(String title, List<WeightedCreditLineAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedCreditLineAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedCreditLineAssignmentReport(title, totals, counts, clock.now());
    }
}
