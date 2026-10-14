package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.fpna.headcountplan.batch.AdaptiveHeadcountPlanBatch;
import com.acme.finance.fpna.headcountplan.batch.HeadcountPlanEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationEstimateFromBatchBridge {
    private AllocationEstimateFromBatchBridge() {}

    public static Map<String, Double> summarizeAdaptiveHeadcountPlanBatchesForEstimate(List<AdaptiveHeadcountPlanBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveHeadcountPlanBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationEstimate> deriveAllocationEstimatesFromBatch(List<AdaptiveHeadcountPlanBatch> items) {
        List<AllocationEstimate> out = new ArrayList<>();
        for (AdaptiveHeadcountPlanBatch item : items) {
            AllocationEstimate derived = AllocationEstimates.newAllocationEstimate(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String assignAllocationEstimate(AllocationEstimate item) {
        return HeadcountPlanEstimatePolicies.headcountPlanEstimateBucket(item.weightedTotal());
    }
}
