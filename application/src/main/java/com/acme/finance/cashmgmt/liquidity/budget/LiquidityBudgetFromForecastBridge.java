package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.cashmgmt.sweep.slot.DefaultSweepSlotPolicies;
import com.acme.finance.cashmgmt.sweep.slot.RollingSweepForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityBudgetFromForecastBridge {
    private LiquidityBudgetFromForecastBridge() {}

    public static Map<String, Double> summarizeRollingSweepForecastsForBudget(List<RollingSweepForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingSweepForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityBudget> deriveLiquidityBudgetsFromForecast(List<RollingSweepForecast> items) {
        List<LiquidityBudget> out = new ArrayList<>();
        for (RollingSweepForecast item : items) {
            LiquidityBudget derived = LiquidityBudgets.newLiquidityBudget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLiquidityBudgetExtra(LiquidityBudget item) {
        return DefaultSweepSlotPolicies.normalizeDefaultSweepSlotCode(item.getCode());
    }
}
