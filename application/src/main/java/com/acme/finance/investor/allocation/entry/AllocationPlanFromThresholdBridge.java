package com.acme.finance.investor.allocation.entry;

import com.acme.finance.investor.fund.recorditem.FundSchedulePolicies;
import com.acme.finance.investor.fund.recorditem.FundThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationPlanFromThresholdBridge {
    private AllocationPlanFromThresholdBridge() {}

    public static Map<String, Double> summarizeFundThresholdsForPlan(List<FundThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationPlan> deriveAllocationPlansFromThreshold(List<FundThreshold> items) {
        List<AllocationPlan> out = new ArrayList<>();
        for (FundThreshold item : items) {
            AllocationPlan derived = AllocationPlans.newAllocationPlan(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectAllocationPlan(AllocationPlan item) {
        return FundSchedulePolicies.fundScheduleBucket(item.projectedLoad());
    }
}
