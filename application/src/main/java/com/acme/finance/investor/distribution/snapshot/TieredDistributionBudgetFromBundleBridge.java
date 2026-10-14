package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.investor.distribution.adjustment.DistributionBundle;
import com.acme.finance.investor.distribution.adjustment.DistributionTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredDistributionBudgetFromBundleBridge {
    private TieredDistributionBudgetFromBundleBridge() {}

    public static Map<String, Double> summarizeDistributionBundlesForBudget(List<DistributionBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredDistributionBudget> deriveTieredDistributionBudgetsFromBundle(List<DistributionBundle> items) {
        List<TieredDistributionBudget> out = new ArrayList<>();
        for (DistributionBundle item : items) {
            TieredDistributionBudget derived = TieredDistributionBudgets.newTieredDistributionBudget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredDistributionBudgetExtra(TieredDistributionBudget item) {
        return DistributionTierPolicies.classifyDistributionTier(item.projectedVolume());
    }
}
