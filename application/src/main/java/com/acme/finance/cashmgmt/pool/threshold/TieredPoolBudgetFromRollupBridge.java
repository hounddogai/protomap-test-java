package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.cashmgmt.cashposition.audit.CashPositionRollup;
import com.acme.finance.cashmgmt.cashposition.audit.CashPositionRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPoolBudgetFromRollupBridge {
    private TieredPoolBudgetFromRollupBridge() {}

    public static Map<String, Double> summarizeCashPositionRollupsForBudget(List<CashPositionRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPoolBudget> deriveTieredPoolBudgetsFromRollup(List<CashPositionRollup> items) {
        List<TieredPoolBudget> out = new ArrayList<>();
        for (CashPositionRollup item : items) {
            TieredPoolBudget derived = TieredPoolBudgets.newTieredPoolBudget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeTieredPoolBudget(TieredPoolBudget item) {
        return CashPositionRollupPolicies.cashPositionRollupWeight(2, true);
    }
}
