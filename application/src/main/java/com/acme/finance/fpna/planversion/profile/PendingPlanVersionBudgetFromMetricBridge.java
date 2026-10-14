package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.fpna.driver.window.ManualDriverMetric;
import com.acme.finance.fpna.driver.window.StrictDriverWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingPlanVersionBudgetFromMetricBridge {
    private PendingPlanVersionBudgetFromMetricBridge() {}

    public static Map<String, Double> summarizeManualDriverMetricsForBudget(List<ManualDriverMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualDriverMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PendingPlanVersionBudget> derivePendingPlanVersionBudgetsFromMetric(List<ManualDriverMetric> items) {
        List<PendingPlanVersionBudget> out = new ArrayList<>();
        for (ManualDriverMetric item : items) {
            PendingPlanVersionBudget derived = PendingPlanVersionBudgets.newPendingPlanVersionBudget(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergePendingPlanVersionBudget(PendingPlanVersionBudget item) {
        return StrictDriverWindowPolicies.normalizeStrictDriverWindowCode(item.getCode());
    }
}
