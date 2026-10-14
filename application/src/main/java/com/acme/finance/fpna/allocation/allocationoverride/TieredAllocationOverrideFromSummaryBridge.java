package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.fpna.allocation.plan.AllocationPlanPolicies;
import com.acme.finance.fpna.allocation.plan.AllocationSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredAllocationOverrideFromSummaryBridge {
    private TieredAllocationOverrideFromSummaryBridge() {}

    public static Map<String, Double> summarizeAllocationSummariesForOverride(List<AllocationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredAllocationOverride> deriveTieredAllocationOverridesFromSummary(List<AllocationSummary> items) {
        List<TieredAllocationOverride> out = new ArrayList<>();
        for (AllocationSummary item : items) {
            TieredAllocationOverride derived = TieredAllocationOverrides.newTieredAllocationOverride(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitTieredAllocationOverride(TieredAllocationOverride item) {
        return AllocationPlanPolicies.normalizeAllocationPlanCode(item.getCode());
    }
}
