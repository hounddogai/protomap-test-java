package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateItemReports {
    private TemplateItemReports() {}

    public static TemplateItemReport buildTemplateItemReport(String title, List<TemplateItem> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TemplateItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TemplateItemReport(title, totals, counts, clock.now());
    }
}
