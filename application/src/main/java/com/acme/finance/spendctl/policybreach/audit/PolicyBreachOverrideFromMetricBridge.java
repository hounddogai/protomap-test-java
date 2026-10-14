package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.spendctl.policybreach.metric.PolicyBreachSummaryPolicies;
import com.acme.finance.spendctl.policybreach.metric.RollingPolicyBreachMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachOverrideFromMetricBridge {
    private PolicyBreachOverrideFromMetricBridge() {}

    public static Map<String, Double> summarizeRollingPolicyBreachMetricsForOverride(List<RollingPolicyBreachMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingPolicyBreachMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachOverride> derivePolicyBreachOverridesFromMetric(List<RollingPolicyBreachMetric> items) {
        List<PolicyBreachOverride> out = new ArrayList<>();
        for (RollingPolicyBreachMetric item : items) {
            PolicyBreachOverride derived = PolicyBreachOverrides.newPolicyBreachOverride(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scorePolicyBreachOverride(PolicyBreachOverride item) {
        return PolicyBreachSummaryPolicies.policyBreachSummaryWeight(1, true);
    }
}
