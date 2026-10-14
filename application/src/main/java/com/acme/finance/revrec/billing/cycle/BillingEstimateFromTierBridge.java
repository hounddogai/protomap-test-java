package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.revrec.billing.checkpoint.BillingTier;
import com.acme.finance.revrec.billing.checkpoint.BillingTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingEstimateFromTierBridge {
    private BillingEstimateFromTierBridge() {}

    public static Map<String, Double> summarizeBillingTiersForEstimate(List<BillingTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BillingEstimate> deriveBillingEstimatesFromTier(List<BillingTier> items) {
        List<BillingEstimate> out = new ArrayList<>();
        for (BillingTier item : items) {
            BillingEstimate derived = BillingEstimates.newBillingEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceBillingEstimate(BillingEstimate item) {
        return BillingTierPolicies.billingTierWeight(7, true);
    }
}
