package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseTemplateReports {
    private PeriodCloseTemplateReports() {}

    public static PeriodCloseTemplateReport buildPeriodCloseTemplateReport(String title, List<PeriodCloseTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseTemplateReport(title, totals, counts, clock.now());
    }
}
