package com.acme.finance.investor.allocation.claim;

import com.acme.finance.investor.allocation.item.AllocationRule;
import com.acme.finance.investor.allocation.item.ManualAllocationLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationMilestoneFromRuleBridge {
    private AllocationMilestoneFromRuleBridge() {}

    public static Map<String, Double> summarizeAllocationRulesForMilestone(List<AllocationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationMilestone> deriveAllocationMilestonesFromRule(List<AllocationRule> items) {
        List<AllocationMilestone> out = new ArrayList<>();
        for (AllocationRule item : items) {
            AllocationMilestone derived = AllocationMilestones.newAllocationMilestone(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeAllocationMilestone(AllocationMilestone item) {
        return ManualAllocationLedgerPolicies.manualAllocationLedgerBucket(item.measuredValue());
    }
}
