package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastBudgetReports {
    private ForecastBudgetReports() {}

    public static ForecastBudgetReport buildForecastBudgetReport(String title, List<ForecastBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ForecastBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ForecastBudgetReport(title, totals, counts, clock.now());
    }
}
