package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.cashmgmt.sweep.manifest.LenientSweepAssignment;
import com.acme.finance.cashmgmt.sweep.manifest.LenientSweepAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ForecastBudgetFromAssignmentBridge {
    private ForecastBudgetFromAssignmentBridge() {}

    public static Map<String, Double> summarizeLenientSweepAssignmentsForBudget(List<LenientSweepAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientSweepAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ForecastBudget> deriveForecastBudgetsFromAssignment(List<LenientSweepAssignment> items) {
        List<ForecastBudget> out = new ArrayList<>();
        for (LenientSweepAssignment item : items) {
            ForecastBudget derived = ForecastBudgets.newForecastBudget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planForecastBudget(ForecastBudget item) {
        return LenientSweepAssignmentPolicies.lenientSweepAssignmentWeight(6, true);
    }
}
