package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.revrec.billing.checkpoint.BillingMilestone;
import com.acme.finance.revrec.billing.checkpoint.BillingMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationGroupFromMilestoneBridge {
    private PerformanceObligationGroupFromMilestoneBridge() {}

    public static Map<String, Double> summarizeBillingMilestonesForGroup(List<BillingMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationGroup> derivePerformanceObligationGroupsFromMilestone(List<BillingMilestone> items) {
        List<PerformanceObligationGroup> out = new ArrayList<>();
        for (BillingMilestone item : items) {
            PerformanceObligationGroup derived = PerformanceObligationGroups.newPerformanceObligationGroup(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignPerformanceObligationGroup(PerformanceObligationGroup item) {
        return BillingMilestonePolicies.billingMilestoneWeight(9, true);
    }
}
