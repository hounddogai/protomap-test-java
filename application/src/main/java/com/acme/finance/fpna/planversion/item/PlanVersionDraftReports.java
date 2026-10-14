package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionDraftReports {
    private PlanVersionDraftReports() {}

    public static PlanVersionDraftReport buildPlanVersionDraftReport(String title, List<PlanVersionDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PlanVersionDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PlanVersionDraftReport(title, totals, counts, clock.now());
    }
}
