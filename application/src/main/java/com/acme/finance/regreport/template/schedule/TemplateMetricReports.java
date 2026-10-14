package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateMetricReports {
    private TemplateMetricReports() {}

    public static TemplateMetricReport buildTemplateMetricReport(String title, List<TemplateMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TemplateMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TemplateMetricReport(title, totals, counts, clock.now());
    }
}
