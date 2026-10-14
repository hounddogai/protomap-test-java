package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.revrec.billing.cycle.BillingCycle;
import com.acme.finance.revrec.billing.cycle.BillingCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralEstimateFromCycleBridge {
    private DeferralEstimateFromCycleBridge() {}

    public static Map<String, Double> summarizeBillingCyclesForEstimate(List<BillingCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralEstimate> deriveDeferralEstimatesFromCycle(List<BillingCycle> items) {
        List<DeferralEstimate> out = new ArrayList<>();
        for (BillingCycle item : items) {
            DeferralEstimate derived = DeferralEstimates.newDeferralEstimate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankDeferralEstimate(DeferralEstimate item) {
        return BillingCyclePolicies.normalizeBillingCycleCode(item.getCode());
    }
}
