package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.closeops.reconciliation.rule.SeasonalReconciliationOverride;
import com.acme.finance.closeops.reconciliation.rule.SeasonalReconciliationOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPeriodCloseAllocationFromOverrideBridge {
    private WeightedPeriodCloseAllocationFromOverrideBridge() {}

    public static Map<String, Double> summarizeSeasonalReconciliationOverridesForAllocation(List<SeasonalReconciliationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalReconciliationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPeriodCloseAllocation> deriveWeightedPeriodCloseAllocationsFromOverride(List<SeasonalReconciliationOverride> items) {
        List<WeightedPeriodCloseAllocation> out = new ArrayList<>();
        for (SeasonalReconciliationOverride item : items) {
            WeightedPeriodCloseAllocation derived = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyWeightedPeriodCloseAllocationExtra(WeightedPeriodCloseAllocation item) {
        return SeasonalReconciliationOverridePolicies.classifySeasonalReconciliationOverride(item.weightedExposure());
    }
}
