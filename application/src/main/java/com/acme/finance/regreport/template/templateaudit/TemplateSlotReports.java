package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateSlotReports {
    private TemplateSlotReports() {}

    public static TemplateSlotReport buildTemplateSlotReport(String title, List<TemplateSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TemplateSlot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TemplateSlotReport(title, totals, counts, clock.now());
    }
}
