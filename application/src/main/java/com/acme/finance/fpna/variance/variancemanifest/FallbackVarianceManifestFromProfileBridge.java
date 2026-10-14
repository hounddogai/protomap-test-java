package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.fpna.allocation.plan.AllocationProfile;
import com.acme.finance.fpna.allocation.plan.AllocationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackVarianceManifestFromProfileBridge {
    private FallbackVarianceManifestFromProfileBridge() {}

    public static Map<String, Double> summarizeAllocationProfilesForManifest(List<AllocationProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackVarianceManifest> deriveFallbackVarianceManifestsFromProfile(List<AllocationProfile> items) {
        List<FallbackVarianceManifest> out = new ArrayList<>();
        for (AllocationProfile item : items) {
            FallbackVarianceManifest derived = FallbackVarianceManifests.newFallbackVarianceManifest(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveFallbackVarianceManifest(FallbackVarianceManifest item) {
        return AllocationSummaryPolicies.normalizeAllocationSummaryCode(item.getCode());
    }
}
