package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.fpna.planversion.versionrollup.GlobalPlanVersionThreshold;
import com.acme.finance.fpna.planversion.versionrollup.PlanVersionAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualVarianceBudgetFromThresholdBridge {
    private ManualVarianceBudgetFromThresholdBridge() {}

    public static Map<String, Double> summarizeGlobalPlanVersionThresholdsForBudget(List<GlobalPlanVersionThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalPlanVersionThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualVarianceBudget> deriveManualVarianceBudgetsFromThreshold(List<GlobalPlanVersionThreshold> items) {
        List<ManualVarianceBudget> out = new ArrayList<>();
        for (GlobalPlanVersionThreshold item : items) {
            ManualVarianceBudget derived = ManualVarianceBudgets.newManualVarianceBudget(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyManualVarianceBudgetExtra(ManualVarianceBudget item) {
        return PlanVersionAuditPolicies.classifyPlanVersionAudit(item.netVolume());
    }
}
