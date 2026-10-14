package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveCapitalCallBudgetReports {
    private AdaptiveCapitalCallBudgetReports() {}

    public static AdaptiveCapitalCallBudgetReport buildAdaptiveCapitalCallBudgetReport(String title, List<AdaptiveCapitalCallBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveCapitalCallBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveCapitalCallBudgetReport(title, totals, counts, clock.now());
    }
}
