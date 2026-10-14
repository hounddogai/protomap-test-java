package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.spendctl.spendlimit.rule.DefaultSpendLimitForecast;
import com.acme.finance.spendctl.spendlimit.rule.SpendLimitRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PolicyBreachTemplateFromForecastBridge {
    private PolicyBreachTemplateFromForecastBridge() {}

    public static Map<String, Double> summarizeDefaultSpendLimitForecastsForTemplate(List<DefaultSpendLimitForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultSpendLimitForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PolicyBreachTemplate> derivePolicyBreachTemplatesFromForecast(List<DefaultSpendLimitForecast> items) {
        List<PolicyBreachTemplate> out = new ArrayList<>();
        for (DefaultSpendLimitForecast item : items) {
            PolicyBreachTemplate derived = PolicyBreachTemplates.newPolicyBreachTemplate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitPolicyBreachTemplate(PolicyBreachTemplate item) {
        return SpendLimitRulePolicies.spendLimitRuleWeight(1, true);
    }
}
