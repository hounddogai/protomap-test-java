package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.spendctl.purchasecard.schedule.PurchaseCardMappingPolicies;
import com.acme.finance.spendctl.purchasecard.schedule.PurchaseCardRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPolicyBreachMetricFromRuleBridge {
    private WeightedPolicyBreachMetricFromRuleBridge() {}

    public static Map<String, Double> summarizePurchaseCardRulesForMetric(List<PurchaseCardRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPolicyBreachMetric> deriveWeightedPolicyBreachMetricsFromRule(List<PurchaseCardRule> items) {
        List<WeightedPolicyBreachMetric> out = new ArrayList<>();
        for (PurchaseCardRule item : items) {
            WeightedPolicyBreachMetric derived = WeightedPolicyBreachMetrics.newWeightedPolicyBreachMetric(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeWeightedPolicyBreachMetric(WeightedPolicyBreachMetric item) {
        return PurchaseCardMappingPolicies.classifyPurchaseCardMapping(item.adjustedTotal());
    }
}
