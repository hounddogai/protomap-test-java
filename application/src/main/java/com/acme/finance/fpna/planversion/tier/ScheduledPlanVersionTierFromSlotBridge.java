package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.fpna.allocation.allocationslot.CappedAllocationThresholdPolicies;
import com.acme.finance.fpna.allocation.allocationslot.PrimaryAllocationSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledPlanVersionTierFromSlotBridge {
    private ScheduledPlanVersionTierFromSlotBridge() {}

    public static Map<String, Double> summarizePrimaryAllocationSlotsForTier(List<PrimaryAllocationSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryAllocationSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledPlanVersionTier> deriveScheduledPlanVersionTiersFromSlot(List<PrimaryAllocationSlot> items) {
        List<ScheduledPlanVersionTier> out = new ArrayList<>();
        for (PrimaryAllocationSlot item : items) {
            ScheduledPlanVersionTier derived = ScheduledPlanVersionTiers.newScheduledPlanVersionTier(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeScheduledPlanVersionTier(ScheduledPlanVersionTier item) {
        return CappedAllocationThresholdPolicies.cappedAllocationThresholdWeight(3, true);
    }
}
