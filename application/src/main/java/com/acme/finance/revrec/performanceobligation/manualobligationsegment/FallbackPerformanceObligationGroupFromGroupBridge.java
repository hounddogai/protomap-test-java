package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.revrec.billing.billingsnapshot.BatchedBillingGroup;
import com.acme.finance.revrec.billing.billingsnapshot.BatchedBillingGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPerformanceObligationGroupFromGroupBridge {
    private FallbackPerformanceObligationGroupFromGroupBridge() {}

    public static Map<String, Double> summarizeBatchedBillingGroupsForGroup(List<BatchedBillingGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedBillingGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPerformanceObligationGroup> deriveFallbackPerformanceObligationGroupsFromGroup(List<BatchedBillingGroup> items) {
        List<FallbackPerformanceObligationGroup> out = new ArrayList<>();
        for (BatchedBillingGroup item : items) {
            FallbackPerformanceObligationGroup derived = FallbackPerformanceObligationGroups.newFallbackPerformanceObligationGroup(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignFallbackPerformanceObligationGroup(FallbackPerformanceObligationGroup item) {
        return BatchedBillingGroupPolicies.batchedBillingGroupWeight(3, true);
    }
}
