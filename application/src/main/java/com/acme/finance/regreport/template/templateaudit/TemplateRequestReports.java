package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateRequestReports {
    private TemplateRequestReports() {}

    public static TemplateRequestReport buildTemplateRequestReport(String title, List<TemplateRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TemplateRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TemplateRequestReport(title, totals, counts, clock.now());
    }
}
