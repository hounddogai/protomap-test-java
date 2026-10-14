package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.spendctl.purchasecard.bundle.PurchaseCardBundle;
import com.acme.finance.spendctl.purchasecard.bundle.PurchaseCardSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingPolicyBreachMetricFromBundleBridge {
    private RollingPolicyBreachMetricFromBundleBridge() {}

    public static Map<String, Double> summarizePurchaseCardBundlesForMetric(List<PurchaseCardBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RollingPolicyBreachMetric> deriveRollingPolicyBreachMetricsFromBundle(List<PurchaseCardBundle> items) {
        List<RollingPolicyBreachMetric> out = new ArrayList<>();
        for (PurchaseCardBundle item : items) {
            RollingPolicyBreachMetric derived = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceRollingPolicyBreachMetric(RollingPolicyBreachMetric item) {
        return PurchaseCardSlotPolicies.classifyPurchaseCardSlot(item.weightedExposure());
    }
}
