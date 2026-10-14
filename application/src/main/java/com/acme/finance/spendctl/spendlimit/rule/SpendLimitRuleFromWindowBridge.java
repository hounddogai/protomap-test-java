package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.spendctl.policybreach.window.PolicyBreachWindow;
import com.acme.finance.spendctl.policybreach.window.PolicyBreachWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitRuleFromWindowBridge {
    private SpendLimitRuleFromWindowBridge() {}

    public static Map<String, Double> summarizePolicyBreachWindowsForRule(List<PolicyBreachWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitRule> deriveSpendLimitRulesFromWindow(List<PolicyBreachWindow> items) {
        List<SpendLimitRule> out = new ArrayList<>();
        for (PolicyBreachWindow item : items) {
            SpendLimitRule derived = SpendLimitRules.newSpendLimitRule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double assignSpendLimitRule(SpendLimitRule item) {
        return PolicyBreachWindowPolicies.policyBreachWindowWeight(6, true);
    }
}
