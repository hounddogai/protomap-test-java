package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.leasing.remeasurement.allocation.RemeasurementAssignment;
import com.acme.finance.leasing.remeasurement.allocation.RemeasurementPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAmortizationBudgetFromAssignmentBridge {
    private LegacyAmortizationBudgetFromAssignmentBridge() {}

    public static Map<String, Double> summarizeRemeasurementAssignmentsForBudget(List<RemeasurementAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAmortizationBudget> deriveLegacyAmortizationBudgetsFromAssignment(List<RemeasurementAssignment> items) {
        List<LegacyAmortizationBudget> out = new ArrayList<>();
        for (RemeasurementAssignment item : items) {
            LegacyAmortizationBudget derived = LegacyAmortizationBudgets.newLegacyAmortizationBudget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double resolveLegacyAmortizationBudget(LegacyAmortizationBudget item) {
        return RemeasurementPlanPolicies.remeasurementPlanWeight(4, true);
    }
}
