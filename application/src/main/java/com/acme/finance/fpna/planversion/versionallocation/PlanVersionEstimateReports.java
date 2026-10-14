package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionEstimateReports {
    private PlanVersionEstimateReports() {}

    public static PlanVersionEstimateReport buildPlanVersionEstimateReport(String title, List<PlanVersionEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionEstimateReport(title, totals, counts, clock.now());
    }
}
