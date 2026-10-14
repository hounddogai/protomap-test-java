package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.cashmgmt.sweep.score.SweepBudget;
import com.acme.finance.cashmgmt.sweep.score.SweepBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastRuleFromBudgetBridge {
    private ForecastRuleFromBudgetBridge() {}

    public static Map<String, Double> summarizeSweepBudgetsForRule(List<SweepBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastRule> deriveForecastRulesFromBudget(List<SweepBudget> items) {
        List<ForecastRule> out = new ArrayList<>();
        for (SweepBudget item : items) {
            ForecastRule derived = ForecastRules.newForecastRule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreForecastRule(ForecastRule item) {
        return SweepBudgetPolicies.sweepBudgetWeight(6, true);
    }
}
