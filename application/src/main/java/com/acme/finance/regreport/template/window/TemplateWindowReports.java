package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateWindowReports {
    private TemplateWindowReports() {}

    public static TemplateWindowReport buildTemplateWindowReport(String title, List<TemplateWindow> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TemplateWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TemplateWindowReport(title, totals, counts, clock.now());
    }
}
