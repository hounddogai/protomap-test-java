package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.cashmgmt.sweep.sweeppolicy.AdaptiveSweepGroupPolicies;
import com.acme.finance.cashmgmt.sweep.sweeppolicy.PrimarySweepTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPoolPolicyFromTierBridge {
    private FallbackPoolPolicyFromTierBridge() {}

    public static Map<String, Double> summarizePrimarySweepTiersForPolicy(List<PrimarySweepTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimarySweepTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPoolPolicy> deriveFallbackPoolPoliciesFromTier(List<PrimarySweepTier> items) {
        List<FallbackPoolPolicy> out = new ArrayList<>();
        for (PrimarySweepTier item : items) {
            FallbackPoolPolicy derived = FallbackPoolPolicies.newFallbackPoolPolicy(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateFallbackPoolPolicy(FallbackPoolPolicy item) {
        return AdaptiveSweepGroupPolicies.classifyAdaptiveSweepGroup(item.netVolume());
    }
}
