package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.leasing.remeasurement.policy.RemeasurementPolicy;
import com.acme.finance.leasing.remeasurement.policy.RemeasurementPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RightOfUseTierFromPolicyBridge {
    private RightOfUseTierFromPolicyBridge() {}

    public static Map<String, Double> summarizeRemeasurementPoliciesForTier(List<RemeasurementPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RightOfUseTier> deriveRightOfUseTiersFromPolicy(List<RemeasurementPolicy> items) {
        List<RightOfUseTier> out = new ArrayList<>();
        for (RemeasurementPolicy item : items) {
            RightOfUseTier derived = RightOfUseTiers.newRightOfUseTier(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRightOfUseTier(RightOfUseTier item) {
        return RemeasurementPolicyPolicies.remeasurementPolicyBucket(item.projectedLoad());
    }
}
