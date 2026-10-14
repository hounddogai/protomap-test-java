package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.fpna.allocation.allocationoverride.AllocationDigestPolicies;
import com.acme.finance.fpna.allocation.allocationoverride.TieredAllocationOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationRollupFromOverrideBridge {
    private AllocationRollupFromOverrideBridge() {}

    public static Map<String, Double> summarizeTieredAllocationOverridesForRollup(List<TieredAllocationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredAllocationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationRollup> deriveAllocationRollupsFromOverride(List<TieredAllocationOverride> items) {
        List<AllocationRollup> out = new ArrayList<>();
        for (TieredAllocationOverride item : items) {
            AllocationRollup derived = AllocationRollups.newAllocationRollup(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleAllocationRollup(AllocationRollup item) {
        return AllocationDigestPolicies.allocationDigestBucket(item.adjustedTotal());
    }
}
