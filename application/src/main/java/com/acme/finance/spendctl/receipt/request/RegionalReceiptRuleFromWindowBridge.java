package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.spendctl.spendlimit.digest.FallbackSpendLimitDigestPolicies;
import com.acme.finance.spendctl.spendlimit.digest.WeightedSpendLimitWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalReceiptRuleFromWindowBridge {
    private RegionalReceiptRuleFromWindowBridge() {}

    public static Map<String, Double> summarizeWeightedSpendLimitWindowsForRule(List<WeightedSpendLimitWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedSpendLimitWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalReceiptRule> deriveRegionalReceiptRulesFromWindow(List<WeightedSpendLimitWindow> items) {
        List<RegionalReceiptRule> out = new ArrayList<>();
        for (WeightedSpendLimitWindow item : items) {
            RegionalReceiptRule derived = RegionalReceiptRules.newRegionalReceiptRule(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double resolveRegionalReceiptRule(RegionalReceiptRule item) {
        return FallbackSpendLimitDigestPolicies.fallbackSpendLimitDigestWeight(6, true);
    }
}
