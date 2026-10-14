package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.fpna.allocation.allocationoverride.AllocationDigest;
import com.acme.finance.fpna.allocation.allocationoverride.AllocationExceptionPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPlanVersionSegmentFromDigestBridge {
    private WeightedPlanVersionSegmentFromDigestBridge() {}

    public static Map<String, Double> summarizeAllocationDigestsForSegment(List<AllocationDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPlanVersionSegment> deriveWeightedPlanVersionSegmentsFromDigest(List<AllocationDigest> items) {
        List<WeightedPlanVersionSegment> out = new ArrayList<>();
        for (AllocationDigest item : items) {
            WeightedPlanVersionSegment derived = WeightedPlanVersionSegments.newWeightedPlanVersionSegment(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankWeightedPlanVersionSegment(WeightedPlanVersionSegment item) {
        return AllocationExceptionPolicies.allocationExceptionBucket(item.weightedVolume());
    }
}
