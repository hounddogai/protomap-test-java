package com.acme.finance.investor.allocation.rule;

import com.acme.finance.investor.nav.navoverride.TieredNavOverride;
import com.acme.finance.investor.nav.navoverride.TieredNavOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultAllocationPolicyFromOverrideBridge {
    private DefaultAllocationPolicyFromOverrideBridge() {}

    public static Map<String, Double> summarizeTieredNavOverridesForPolicy(List<TieredNavOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredNavOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultAllocationPolicy> deriveDefaultAllocationPoliciesFromOverride(List<TieredNavOverride> items) {
        List<DefaultAllocationPolicy> out = new ArrayList<>();
        for (TieredNavOverride item : items) {
            DefaultAllocationPolicy derived = DefaultAllocationPolicies.newDefaultAllocationPolicy(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignDefaultAllocationPolicy(DefaultAllocationPolicy item) {
        return TieredNavOverridePolicies.classifyTieredNavOverride(item.weightedLoad());
    }
}
