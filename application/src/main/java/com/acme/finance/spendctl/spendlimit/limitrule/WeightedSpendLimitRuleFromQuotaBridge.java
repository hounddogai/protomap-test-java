package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.spendctl.spendlimit.proposal.PrimarySpendLimitQuota;
import com.acme.finance.spendctl.spendlimit.proposal.PrimarySpendLimitQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedSpendLimitRuleFromQuotaBridge {
    private WeightedSpendLimitRuleFromQuotaBridge() {}

    public static Map<String, Double> summarizePrimarySpendLimitQuotasForRule(List<PrimarySpendLimitQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimarySpendLimitQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedSpendLimitRule> deriveWeightedSpendLimitRulesFromQuota(List<PrimarySpendLimitQuota> items) {
        List<WeightedSpendLimitRule> out = new ArrayList<>();
        for (PrimarySpendLimitQuota item : items) {
            WeightedSpendLimitRule derived = WeightedSpendLimitRules.newWeightedSpendLimitRule(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectWeightedSpendLimitRule(WeightedSpendLimitRule item) {
        return PrimarySpendLimitQuotaPolicies.primarySpendLimitQuotaWeight(8, true);
    }
}
