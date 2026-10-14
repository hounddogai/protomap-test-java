package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.spendctl.policybreach.draft.LenientPolicyBreachForecastPolicies;
import com.acme.finance.spendctl.policybreach.draft.ScheduledPolicyBreachRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardSummaryFromRuleBridge {
    private PurchaseCardSummaryFromRuleBridge() {}

    public static Map<String, Double> summarizeScheduledPolicyBreachRulesForSummary(List<ScheduledPolicyBreachRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPolicyBreachRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardSummary> derivePurchaseCardSummariesFromRule(List<ScheduledPolicyBreachRule> items) {
        List<PurchaseCardSummary> out = new ArrayList<>();
        for (ScheduledPolicyBreachRule item : items) {
            PurchaseCardSummary derived = PurchaseCardSummaries.newPurchaseCardSummary(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String derivePurchaseCardSummary(PurchaseCardSummary item) {
        return LenientPolicyBreachForecastPolicies.normalizeLenientPolicyBreachForecastCode(item.getCode());
    }
}
