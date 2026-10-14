package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachDraftReports {
    private LimitBreachDraftReports() {}

    public static LimitBreachDraftReport buildLimitBreachDraftReport(String title, List<LimitBreachDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LimitBreachDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LimitBreachDraftReport(title, totals, counts, clock.now());
    }
}
