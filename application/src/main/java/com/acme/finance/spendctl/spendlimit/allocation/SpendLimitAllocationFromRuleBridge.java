package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.spendctl.spendlimit.limitrule.LegacySpendLimitWindowPolicies;
import com.acme.finance.spendctl.spendlimit.limitrule.WeightedSpendLimitRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitAllocationFromRuleBridge {
    private SpendLimitAllocationFromRuleBridge() {}

    public static Map<String, Double> summarizeWeightedSpendLimitRulesForAllocation(List<WeightedSpendLimitRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedSpendLimitRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitAllocation> deriveSpendLimitAllocationsFromRule(List<WeightedSpendLimitRule> items) {
        List<SpendLimitAllocation> out = new ArrayList<>();
        for (WeightedSpendLimitRule item : items) {
            SpendLimitAllocation derived = SpendLimitAllocations.newSpendLimitAllocation(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applySpendLimitAllocation(SpendLimitAllocation item) {
        return LegacySpendLimitWindowPolicies.normalizeLegacySpendLimitWindowCode(item.getCode());
    }
}
