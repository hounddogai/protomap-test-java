package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientHeadcountPlanSummaryReports {
    private LenientHeadcountPlanSummaryReports() {}

    public static LenientHeadcountPlanSummaryReport buildLenientHeadcountPlanSummaryReport(String title, List<LenientHeadcountPlanSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientHeadcountPlanSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientHeadcountPlanSummaryReport(title, totals, counts, clock.now());
    }
}
