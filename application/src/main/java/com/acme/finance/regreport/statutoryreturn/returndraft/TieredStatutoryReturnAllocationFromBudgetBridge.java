package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.regreport.filing.metric.FilingBudget;
import com.acme.finance.regreport.filing.metric.RollingFilingMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredStatutoryReturnAllocationFromBudgetBridge {
    private TieredStatutoryReturnAllocationFromBudgetBridge() {}

    public static Map<String, Double> summarizeFilingBudgetsForAllocation(List<FilingBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredStatutoryReturnAllocation> deriveTieredStatutoryReturnAllocationsFromBudget(List<FilingBudget> items) {
        List<TieredStatutoryReturnAllocation> out = new ArrayList<>();
        for (FilingBudget item : items) {
            TieredStatutoryReturnAllocation derived = TieredStatutoryReturnAllocations.newTieredStatutoryReturnAllocation(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredStatutoryReturnAllocationExtra(TieredStatutoryReturnAllocation item) {
        return RollingFilingMetricPolicies.classifyRollingFilingMetric(item.effectiveTotal());
    }
}
