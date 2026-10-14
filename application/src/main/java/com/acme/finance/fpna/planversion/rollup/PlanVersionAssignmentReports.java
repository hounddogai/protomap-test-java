package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionAssignmentReports {
    private PlanVersionAssignmentReports() {}

    public static PlanVersionAssignmentReport buildPlanVersionAssignmentReport(String title, List<PlanVersionAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionAssignmentReport(title, totals, counts, clock.now());
    }
}
