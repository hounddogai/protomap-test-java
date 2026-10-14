package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.investor.allocation.metric.AllocationTier;
import com.acme.finance.investor.allocation.metric.AllocationTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredDistributionBudgetFromTierBridge {
    private TieredDistributionBudgetFromTierBridge() {}

    public static Map<String, Double> summarizeAllocationTiersForBudget(List<AllocationTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredDistributionBudget> deriveTieredDistributionBudgetsFromTier(List<AllocationTier> items) {
        List<TieredDistributionBudget> out = new ArrayList<>();
        for (AllocationTier item : items) {
            TieredDistributionBudget derived = TieredDistributionBudgets.newTieredDistributionBudget(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredDistributionBudget(TieredDistributionBudget item) {
        return AllocationTierPolicies.normalizeAllocationTierCode(item.getCode());
    }
}
