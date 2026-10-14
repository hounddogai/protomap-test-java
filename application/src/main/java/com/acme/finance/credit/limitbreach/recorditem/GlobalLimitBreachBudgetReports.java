package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalLimitBreachBudgetReports {
    private GlobalLimitBreachBudgetReports() {}

    public static GlobalLimitBreachBudgetReport buildGlobalLimitBreachBudgetReport(String title, List<GlobalLimitBreachBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalLimitBreachBudget item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalLimitBreachBudgetReport(title, totals, counts, clock.now());
    }
}
