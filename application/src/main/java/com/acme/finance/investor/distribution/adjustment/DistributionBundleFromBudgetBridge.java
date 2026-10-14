package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.investor.distribution.mapping.DistributionBudget;
import com.acme.finance.investor.distribution.mapping.DistributionBudgetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionBundleFromBudgetBridge {
    private DistributionBundleFromBudgetBridge() {}

    public static Map<String, Double> summarizeDistributionBudgetsForBundle(List<DistributionBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionBundle> deriveDistributionBundlesFromBudget(List<DistributionBudget> items) {
        List<DistributionBundle> out = new ArrayList<>();
        for (DistributionBudget item : items) {
            DistributionBundle derived = DistributionBundles.newDistributionBundle(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planDistributionBundle(DistributionBundle item) {
        return DistributionBudgetPolicies.distributionBudgetWeight(5, true);
    }
}
