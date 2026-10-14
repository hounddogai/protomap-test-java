package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.fpna.driver.forecast.DriverTier;
import com.acme.finance.fpna.driver.forecast.StrictDriverTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationPolicyFromTierBridge {
    private AllocationPolicyFromTierBridge() {}

    public static Map<String, Double> summarizeDriverTiersForPolicy(List<DriverTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationPolicy> deriveAllocationPoliciesFromTier(List<DriverTier> items) {
        List<AllocationPolicy> out = new ArrayList<>();
        for (DriverTier item : items) {
            AllocationPolicy derived = AllocationPolicies.newAllocationPolicy(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeAllocationPolicy(AllocationPolicy item) {
        return StrictDriverTierPolicies.strictDriverTierBucket(item.adjustedTotal());
    }
}
