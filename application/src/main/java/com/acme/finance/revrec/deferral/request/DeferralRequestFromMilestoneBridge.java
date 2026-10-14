package com.acme.finance.revrec.deferral.request;

import com.acme.finance.revrec.billing.checkpoint.BillingMilestone;
import com.acme.finance.revrec.billing.checkpoint.BillingTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralRequestFromMilestoneBridge {
    private DeferralRequestFromMilestoneBridge() {}

    public static Map<String, Double> summarizeBillingMilestonesForRequest(List<BillingMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralRequest> deriveDeferralRequestsFromMilestone(List<BillingMilestone> items) {
        List<DeferralRequest> out = new ArrayList<>();
        for (BillingMilestone item : items) {
            DeferralRequest derived = DeferralRequests.newDeferralRequest(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignDeferralRequest(DeferralRequest item) {
        return BillingTierPolicies.billingTierWeight(5, true);
    }
}
