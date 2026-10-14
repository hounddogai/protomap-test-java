package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationTemplateReports {
    private PerformanceObligationTemplateReports() {}

    public static PerformanceObligationTemplateReport buildPerformanceObligationTemplateReport(String title, List<PerformanceObligationTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PerformanceObligationTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PerformanceObligationTemplateReport(title, totals, counts, clock.now());
    }
}
