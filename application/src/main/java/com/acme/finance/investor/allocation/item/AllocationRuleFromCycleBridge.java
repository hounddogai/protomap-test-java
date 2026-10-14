package com.acme.finance.investor.allocation.item;

import com.acme.finance.investor.allocation.allocationvariance.PrimaryAllocationVariancePolicies;
import com.acme.finance.investor.allocation.allocationvariance.StrictAllocationCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationRuleFromCycleBridge {
    private AllocationRuleFromCycleBridge() {}

    public static Map<String, Double> summarizeStrictAllocationCyclesForRule(List<StrictAllocationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAllocationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationRule> deriveAllocationRulesFromCycle(List<StrictAllocationCycle> items) {
        List<AllocationRule> out = new ArrayList<>();
        for (StrictAllocationCycle item : items) {
            AllocationRule derived = AllocationRules.newAllocationRule(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileAllocationRule(AllocationRule item) {
        return PrimaryAllocationVariancePolicies.primaryAllocationVarianceBucket(item.netLoad());
    }
}
