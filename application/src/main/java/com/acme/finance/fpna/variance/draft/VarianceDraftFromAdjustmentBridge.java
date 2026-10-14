package com.acme.finance.fpna.variance.draft;

import com.acme.finance.fpna.allocation.policy.AllocationAdjustment;
import com.acme.finance.fpna.allocation.policy.AllocationAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VarianceDraftFromAdjustmentBridge {
    private VarianceDraftFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeAllocationAdjustmentsForDraft(List<AllocationAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<VarianceDraft> deriveVarianceDraftsFromAdjustment(List<AllocationAdjustment> items) {
        List<VarianceDraft> out = new ArrayList<>();
        for (AllocationAdjustment item : items) {
            VarianceDraft derived = VarianceDrafts.newVarianceDraft(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeVarianceDraft(VarianceDraft item) {
        return AllocationAdjustmentPolicies.allocationAdjustmentBucket(item.weightedValue());
    }
}
