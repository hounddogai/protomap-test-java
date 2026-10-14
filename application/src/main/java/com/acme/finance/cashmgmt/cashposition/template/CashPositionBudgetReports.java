package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionBudgetReports {
    private CashPositionBudgetReports() {}

    public static CashPositionBudgetReport buildCashPositionBudgetReport(String title, List<CashPositionBudget> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CashPositionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CashPositionBudgetReport(title, totals, counts, clock.now());
    }
}
