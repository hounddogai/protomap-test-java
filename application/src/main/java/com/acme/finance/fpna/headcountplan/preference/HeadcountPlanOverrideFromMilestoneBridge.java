package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.fpna.allocation.manifest.AllocationManifestPolicies;
import com.acme.finance.fpna.allocation.manifest.AllocationMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class HeadcountPlanOverrideFromMilestoneBridge {
    private HeadcountPlanOverrideFromMilestoneBridge() {}

    public static Map<String, Double> summarizeAllocationMilestonesForOverride(List<AllocationMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<HeadcountPlanOverride> deriveHeadcountPlanOverridesFromMilestone(List<AllocationMilestone> items) {
        List<HeadcountPlanOverride> out = new ArrayList<>();
        for (AllocationMilestone item : items) {
            HeadcountPlanOverride derived = HeadcountPlanOverrides.newHeadcountPlanOverride(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitHeadcountPlanOverride(HeadcountPlanOverride item) {
        return AllocationManifestPolicies.classifyAllocationManifest(item.weightedExposure());
    }
}
