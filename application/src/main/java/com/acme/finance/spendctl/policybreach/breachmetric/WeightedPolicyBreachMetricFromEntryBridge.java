package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.spendctl.policybreach.batch.PolicyBreachEntry;
import com.acme.finance.spendctl.policybreach.batch.PolicyBreachEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPolicyBreachMetricFromEntryBridge {
    private WeightedPolicyBreachMetricFromEntryBridge() {}

    public static Map<String, Double> summarizePolicyBreachEntriesForMetric(List<PolicyBreachEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPolicyBreachMetric> deriveWeightedPolicyBreachMetricsFromEntry(List<PolicyBreachEntry> items) {
        List<WeightedPolicyBreachMetric> out = new ArrayList<>();
        for (PolicyBreachEntry item : items) {
            WeightedPolicyBreachMetric derived = WeightedPolicyBreachMetrics.newWeightedPolicyBreachMetric(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchWeightedPolicyBreachMetric(WeightedPolicyBreachMetric item) {
        return PolicyBreachEntryPolicies.classifyPolicyBreachEntry(item.adjustedTotal());
    }
}
