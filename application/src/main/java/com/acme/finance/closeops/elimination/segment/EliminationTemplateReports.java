package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationTemplateReports {
    private EliminationTemplateReports() {}

    public static EliminationTemplateReport buildEliminationTemplateReport(String title, List<EliminationTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (EliminationTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new EliminationTemplateReport(title, totals, counts, clock.now());
    }
}
