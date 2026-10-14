package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantTemplateReports {
    private CovenantTemplateReports() {}

    public static CovenantTemplateReport buildCovenantTemplateReport(String title, List<CovenantTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CovenantTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CovenantTemplateReport(title, totals, counts, clock.now());
    }
}
