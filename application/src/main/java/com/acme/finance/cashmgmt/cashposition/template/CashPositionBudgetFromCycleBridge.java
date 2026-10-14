package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.cashmgmt.liquidity.milestone.LiquidityCycle;
import com.acme.finance.cashmgmt.liquidity.milestone.LiquidityMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionBudgetFromCycleBridge {
    private CashPositionBudgetFromCycleBridge() {}

    public static Map<String, Double> summarizeLiquidityCyclesForBudget(List<LiquidityCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionBudget> deriveCashPositionBudgetsFromCycle(List<LiquidityCycle> items) {
        List<CashPositionBudget> out = new ArrayList<>();
        for (LiquidityCycle item : items) {
            CashPositionBudget derived = CashPositionBudgets.newCashPositionBudget(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeCashPositionBudget(CashPositionBudget item) {
        return LiquidityMilestonePolicies.liquidityMilestoneWeight(3, true);
    }
}
