package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionSlotReports {
    private PlanVersionSlotReports() {}

    public static PlanVersionSlotReport buildPlanVersionSlotReport(String title, List<PlanVersionSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionSlot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionSlotReport(title, totals, counts, clock.now());
    }
}
