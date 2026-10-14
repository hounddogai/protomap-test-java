package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplatePolicyReports {
    private TemplatePolicyReports() {}

    public static TemplatePolicyReport buildTemplatePolicyReport(String title, List<TemplatePolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TemplatePolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TemplatePolicyReport(title, totals, counts, clock.now());
    }
}
