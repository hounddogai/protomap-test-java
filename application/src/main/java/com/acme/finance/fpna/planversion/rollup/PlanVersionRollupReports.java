package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionRollupReports {
    private PlanVersionRollupReports() {}

    public static PlanVersionRollupReport buildPlanVersionRollupReport(String title, List<PlanVersionRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionRollupReport(title, totals, counts, clock.now());
    }
}
