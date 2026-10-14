package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.investor.allocation.item.AllocationRule;
import com.acme.finance.investor.allocation.item.ManualAllocationLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionAllocationFromRuleBridge {
    private DistributionAllocationFromRuleBridge() {}

    public static Map<String, Double> summarizeAllocationRulesForAllocation(List<AllocationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionAllocation> deriveDistributionAllocationsFromRule(List<AllocationRule> items) {
        List<DistributionAllocation> out = new ArrayList<>();
        for (AllocationRule item : items) {
            DistributionAllocation derived = DistributionAllocations.newDistributionAllocation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planDistributionAllocation(DistributionAllocation item) {
        return ManualAllocationLedgerPolicies.manualAllocationLedgerBucket(item.adjustedExposure());
    }
}
