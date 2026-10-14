package com.acme.finance.revrec.billing.rule;

import com.acme.finance.revrec.performanceobligation.obligationentry.FallbackPerformanceObligationEntry;
import com.acme.finance.revrec.performanceobligation.obligationentry.PerformanceObligationDraftPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingRuleFromEntryBridge {
    private BillingRuleFromEntryBridge() {}

    public static Map<String, Double> summarizeFallbackPerformanceObligationEntriesForRule(List<FallbackPerformanceObligationEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPerformanceObligationEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BillingRule> deriveBillingRulesFromEntry(List<FallbackPerformanceObligationEntry> items) {
        List<BillingRule> out = new ArrayList<>();
        for (FallbackPerformanceObligationEntry item : items) {
            BillingRule derived = BillingRules.newBillingRule(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double scoreBillingRule(BillingRule item) {
        return PerformanceObligationDraftPolicies.performanceObligationDraftWeight(8, true);
    }
}
