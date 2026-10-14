package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.investor.allocation.entry.AllocationBaseline;
import com.acme.finance.investor.allocation.entry.WeightedAllocationEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAllocationCycleFromBaselineBridge {
    private StrictAllocationCycleFromBaselineBridge() {}

    public static Map<String, Double> summarizeAllocationBaselinesForCycle(List<AllocationBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAllocationCycle> deriveStrictAllocationCyclesFromBaseline(List<AllocationBaseline> items) {
        List<StrictAllocationCycle> out = new ArrayList<>();
        for (AllocationBaseline item : items) {
            StrictAllocationCycle derived = StrictAllocationCycles.newStrictAllocationCycle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyStrictAllocationCycle(StrictAllocationCycle item) {
        return WeightedAllocationEntryPolicies.weightedAllocationEntryBucket(item.projectedExposure());
    }
}
