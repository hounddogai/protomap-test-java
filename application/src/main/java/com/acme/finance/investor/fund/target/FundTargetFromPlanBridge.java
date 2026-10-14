package com.acme.finance.investor.fund.target;

import com.acme.finance.investor.allocation.entry.AllocationEntryPolicies;
import com.acme.finance.investor.allocation.entry.AllocationPlan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundTargetFromPlanBridge {
    private FundTargetFromPlanBridge() {}

    public static Map<String, Double> summarizeAllocationPlansForTarget(List<AllocationPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FundTarget> deriveFundTargetsFromPlan(List<AllocationPlan> items) {
        List<FundTarget> out = new ArrayList<>();
        for (AllocationPlan item : items) {
            FundTarget derived = FundTargets.newFundTarget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeFundTarget(FundTarget item) {
        return AllocationEntryPolicies.normalizeAllocationEntryCode(item.getCode());
    }
}
