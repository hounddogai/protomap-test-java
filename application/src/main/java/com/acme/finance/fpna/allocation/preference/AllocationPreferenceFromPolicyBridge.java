package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.fpna.variance.profile.PendingVariancePolicy;
import com.acme.finance.fpna.variance.profile.VarianceSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationPreferenceFromPolicyBridge {
    private AllocationPreferenceFromPolicyBridge() {}

    public static Map<String, Double> summarizePendingVariancePoliciesForPreference(List<PendingVariancePolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingVariancePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationPreference> deriveAllocationPreferencesFromPolicy(List<PendingVariancePolicy> items) {
        List<AllocationPreference> out = new ArrayList<>();
        for (PendingVariancePolicy item : items) {
            AllocationPreference derived = AllocationPreferences.newAllocationPreference(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateAllocationPreference(AllocationPreference item) {
        return VarianceSnapshotPolicies.normalizeVarianceSnapshotCode(item.getCode());
    }
}
