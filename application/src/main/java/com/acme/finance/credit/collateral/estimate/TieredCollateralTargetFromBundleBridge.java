package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.credit.limitbreach.breachbundle.BatchedLimitBreachBundle;
import com.acme.finance.credit.limitbreach.breachbundle.LimitBreachBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredCollateralTargetFromBundleBridge {
    private TieredCollateralTargetFromBundleBridge() {}

    public static Map<String, Double> summarizeBatchedLimitBreachBundlesForTarget(List<BatchedLimitBreachBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedLimitBreachBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredCollateralTarget> deriveTieredCollateralTargetsFromBundle(List<BatchedLimitBreachBundle> items) {
        List<TieredCollateralTarget> out = new ArrayList<>();
        for (BatchedLimitBreachBundle item : items) {
            TieredCollateralTarget derived = TieredCollateralTargets.newTieredCollateralTarget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeTieredCollateralTarget(TieredCollateralTarget item) {
        return LimitBreachBudgetPolicies.limitBreachBudgetWeight(9, true);
    }
}
