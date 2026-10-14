package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.investor.capitalcall.tier.CapitalCallForecast;
import com.acme.finance.investor.capitalcall.tier.CapitalCallMappingPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallRuleFromForecastBridge {
    private CapitalCallRuleFromForecastBridge() {}

    public static Map<String, Double> summarizeCapitalCallForecastsForRule(List<CapitalCallForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CapitalCallForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallRule> deriveCapitalCallRulesFromForecast(List<CapitalCallForecast> items) {
        List<CapitalCallRule> out = new ArrayList<>();
        for (CapitalCallForecast item : items) {
            CapitalCallRule derived = CapitalCallRules.newCapitalCallRule(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeCapitalCallRule(CapitalCallRule item) {
        return CapitalCallMappingPolicies.capitalCallMappingWeight(2, true);
    }
}
