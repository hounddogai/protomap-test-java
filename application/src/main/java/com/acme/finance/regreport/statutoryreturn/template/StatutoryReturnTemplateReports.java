package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnTemplateReports {
    private StatutoryReturnTemplateReports() {}

    public static StatutoryReturnTemplateReport buildStatutoryReturnTemplateReport(String title, List<StatutoryReturnTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StatutoryReturnTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StatutoryReturnTemplateReport(title, totals, counts, clock.now());
    }
}
