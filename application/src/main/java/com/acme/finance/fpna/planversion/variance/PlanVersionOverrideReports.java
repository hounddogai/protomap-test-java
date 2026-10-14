package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionOverrideReports {
    private PlanVersionOverrideReports() {}

    public static PlanVersionOverrideReport buildPlanVersionOverrideReport(String title, List<PlanVersionOverride> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionOverride item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionOverrideReport(title, totals, counts, clock.now());
    }
}
