package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackHeadcountPlanDraftReports {
    private FallbackHeadcountPlanDraftReports() {}

    public static FallbackHeadcountPlanDraftReport buildFallbackHeadcountPlanDraftReport(String title, List<FallbackHeadcountPlanDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackHeadcountPlanDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackHeadcountPlanDraftReport(title, totals, counts, clock.now());
    }
}
