package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationBudgetReports {
    private ConsolidationBudgetReports() {}

    public static ConsolidationBudgetReport buildConsolidationBudgetReport(String title, List<ConsolidationBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ConsolidationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ConsolidationBudgetReport(title, totals, counts, clock.now());
    }
}
