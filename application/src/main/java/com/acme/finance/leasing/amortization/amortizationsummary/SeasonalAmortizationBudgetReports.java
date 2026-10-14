package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalAmortizationBudgetReports {
    private SeasonalAmortizationBudgetReports() {}

    public static SeasonalAmortizationBudgetReport buildSeasonalAmortizationBudgetReport(String title, List<SeasonalAmortizationBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalAmortizationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalAmortizationBudgetReport(title, totals, counts, clock.now());
    }
}
