package com.acme.finance.fpna.driver.rule;

import com.acme.finance.fpna.planversion.preference.GlobalPlanVersionPreferencePolicies;
import com.acme.finance.fpna.planversion.preference.PlanVersionBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredDriverBaselineFromBudgetBridge {
    private TieredDriverBaselineFromBudgetBridge() {}

    public static Map<String, Double> summarizePlanVersionBudgetsForBaseline(List<PlanVersionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredDriverBaseline> deriveTieredDriverBaselinesFromBudget(List<PlanVersionBudget> items) {
        List<TieredDriverBaseline> out = new ArrayList<>();
        for (PlanVersionBudget item : items) {
            TieredDriverBaseline derived = TieredDriverBaselines.newTieredDriverBaseline(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateTieredDriverBaseline(TieredDriverBaseline item) {
        return GlobalPlanVersionPreferencePolicies.globalPlanVersionPreferenceBucket(item.projectedTotal());
    }
}
