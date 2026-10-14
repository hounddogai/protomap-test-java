package com.acme.finance.fpna.driver.variance;

import com.acme.finance.fpna.planversion.allocation.ManualPlanVersionBudget;
import com.acme.finance.fpna.planversion.allocation.PendingPlanVersionItemPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedDriverVarianceFromBudgetBridge {
    private CappedDriverVarianceFromBudgetBridge() {}

    public static Map<String, Double> summarizeManualPlanVersionBudgetsForVariance(List<ManualPlanVersionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPlanVersionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedDriverVariance> deriveCappedDriverVariancesFromBudget(List<ManualPlanVersionBudget> items) {
        List<CappedDriverVariance> out = new ArrayList<>();
        for (ManualPlanVersionBudget item : items) {
            CappedDriverVariance derived = CappedDriverVariances.newCappedDriverVariance(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileCappedDriverVariance(CappedDriverVariance item) {
        return PendingPlanVersionItemPolicies.normalizePendingPlanVersionItemCode(item.getCode());
    }
}
