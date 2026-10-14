package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateDraftReports {
    private TemplateDraftReports() {}

    public static TemplateDraftReport buildTemplateDraftReport(String title, List<TemplateDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TemplateDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TemplateDraftReport(title, totals, counts, clock.now());
    }
}
