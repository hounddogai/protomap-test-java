package com.acme.finance.revrec.billing.template;

import com.acme.finance.revrec.deferral.review.DeferralMapping;
import com.acme.finance.revrec.deferral.review.PrimaryDeferralTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingMetricFromMappingBridge {
    private BillingMetricFromMappingBridge() {}

    public static Map<String, Double> summarizeDeferralMappingsForMetric(List<DeferralMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BillingMetric> deriveBillingMetricsFromMapping(List<DeferralMapping> items) {
        List<BillingMetric> out = new ArrayList<>();
        for (DeferralMapping item : items) {
            BillingMetric derived = BillingMetrics.newBillingMetric(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileBillingMetric(BillingMetric item) {
        return PrimaryDeferralTierPolicies.primaryDeferralTierWeight(1, true);
    }
}
