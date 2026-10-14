package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.spendctl.policybreach.breachmetric.PolicyBreachBudget;
import com.acme.finance.spendctl.policybreach.breachmetric.WeightedPolicyBreachMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitAuditFromBudgetBridge {
    private SpendLimitAuditFromBudgetBridge() {}

    public static Map<String, Double> summarizePolicyBreachBudgetsForAudit(List<PolicyBreachBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitAudit> deriveSpendLimitAuditsFromBudget(List<PolicyBreachBudget> items) {
        List<SpendLimitAudit> out = new ArrayList<>();
        for (PolicyBreachBudget item : items) {
            SpendLimitAudit derived = SpendLimitAudits.newSpendLimitAudit(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveSpendLimitAudit(SpendLimitAudit item) {
        return WeightedPolicyBreachMetricPolicies.classifyWeightedPolicyBreachMetric(item.effectiveTotal());
    }
}
