package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.leasing.amortization.amortizationrule.LegacyAmortizationBudget;
import com.acme.finance.leasing.amortization.amortizationrule.RegionalAmortizationRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictRemeasurementPlanFromBudgetBridge {
    private StrictRemeasurementPlanFromBudgetBridge() {}

    public static Map<String, Double> summarizeLegacyAmortizationBudgetsForPlan(List<LegacyAmortizationBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAmortizationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StrictRemeasurementPlan> deriveStrictRemeasurementPlansFromBudget(List<LegacyAmortizationBudget> items) {
        List<StrictRemeasurementPlan> out = new ArrayList<>();
        for (LegacyAmortizationBudget item : items) {
            StrictRemeasurementPlan derived = StrictRemeasurementPlans.newStrictRemeasurementPlan(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectStrictRemeasurementPlan(StrictRemeasurementPlan item) {
        return RegionalAmortizationRulePolicies.regionalAmortizationRuleBucket(item.measuredValue());
    }
}
