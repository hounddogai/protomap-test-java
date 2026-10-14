package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionMetricReports {
    private PlanVersionMetricReports() {}

    public static PlanVersionMetricReport buildPlanVersionMetricReport(String title, List<PlanVersionMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionMetricReport(title, totals, counts, clock.now());
    }
}
