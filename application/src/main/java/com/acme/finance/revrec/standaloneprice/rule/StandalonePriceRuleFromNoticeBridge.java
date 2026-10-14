package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.revrec.billing.slot.BillingNotice;
import com.acme.finance.revrec.billing.slot.BillingSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceRuleFromNoticeBridge {
    private StandalonePriceRuleFromNoticeBridge() {}

    public static Map<String, Double> summarizeBillingNoticesForRule(List<BillingNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceRule> deriveStandalonePriceRulesFromNotice(List<BillingNotice> items) {
        List<StandalonePriceRule> out = new ArrayList<>();
        for (BillingNotice item : items) {
            StandalonePriceRule derived = StandalonePriceRules.newStandalonePriceRule(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeStandalonePriceRule(StandalonePriceRule item) {
        return BillingSlotPolicies.billingSlotWeight(5, true);
    }
}
