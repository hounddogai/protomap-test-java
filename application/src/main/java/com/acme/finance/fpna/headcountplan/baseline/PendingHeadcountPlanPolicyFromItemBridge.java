package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.fpna.planversion.tier.CappedPlanVersionItem;
import com.acme.finance.fpna.planversion.tier.ScheduledPlanVersionTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingHeadcountPlanPolicyFromItemBridge {
    private PendingHeadcountPlanPolicyFromItemBridge() {}

    public static Map<String, Double> summarizeCappedPlanVersionItemsForPolicy(List<CappedPlanVersionItem> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedPlanVersionItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingHeadcountPlanPolicy> derivePendingHeadcountPlanPoliciesFromItem(List<CappedPlanVersionItem> items) {
        List<PendingHeadcountPlanPolicy> out = new ArrayList<>();
        for (CappedPlanVersionItem item : items) {
            PendingHeadcountPlanPolicy derived = PendingHeadcountPlanPolicies.newPendingHeadcountPlanPolicy(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcilePendingHeadcountPlanPolicy(PendingHeadcountPlanPolicy item) {
        return ScheduledPlanVersionTierPolicies.scheduledPlanVersionTierBucket(item.measuredValue());
    }
}
