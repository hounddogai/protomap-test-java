package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.fpna.variance.request.VarianceMilestone;
import com.acme.finance.fpna.variance.request.VarianceRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationManifestFromMilestoneBridge {
    private AllocationManifestFromMilestoneBridge() {}

    public static Map<String, Double> summarizeVarianceMilestonesForManifest(List<VarianceMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationManifest> deriveAllocationManifestsFromMilestone(List<VarianceMilestone> items) {
        List<AllocationManifest> out = new ArrayList<>();
        for (VarianceMilestone item : items) {
            AllocationManifest derived = AllocationManifests.newAllocationManifest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planAllocationManifest(AllocationManifest item) {
        return VarianceRequestPolicies.normalizeVarianceRequestCode(item.getCode());
    }
}
