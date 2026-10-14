package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.closeops.periodclose.closeallocation.SeasonalPeriodCloseAllocation;
import com.acme.finance.closeops.periodclose.closeallocation.SeasonalPeriodCloseAllocationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedConsolidationEstimateFromAllocationBridge {
    private WeightedConsolidationEstimateFromAllocationBridge() {}

    public static Map<String, Double> summarizeSeasonalPeriodCloseAllocationsForEstimate(List<SeasonalPeriodCloseAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalPeriodCloseAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedConsolidationEstimate> deriveWeightedConsolidationEstimatesFromAllocation(List<SeasonalPeriodCloseAllocation> items) {
        List<WeightedConsolidationEstimate> out = new ArrayList<>();
        for (SeasonalPeriodCloseAllocation item : items) {
            WeightedConsolidationEstimate derived = WeightedConsolidationEstimates.newWeightedConsolidationEstimate(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeWeightedConsolidationEstimate(WeightedConsolidationEstimate item) {
        return SeasonalPeriodCloseAllocationPolicies.normalizeSeasonalPeriodCloseAllocationCode(item.getCode());
    }
}
