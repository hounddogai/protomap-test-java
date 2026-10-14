package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.spendctl.receipt.notice.PrimaryReceiptRule;
import com.acme.finance.spendctl.receipt.notice.ReceiptVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedReceiptRuleFromRuleBridge {
    private WeightedReceiptRuleFromRuleBridge() {}

    public static Map<String, Double> summarizePrimaryReceiptRulesForRule(List<PrimaryReceiptRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryReceiptRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedReceiptRule> deriveWeightedReceiptRulesFromRule(List<PrimaryReceiptRule> items) {
        List<WeightedReceiptRule> out = new ArrayList<>();
        for (PrimaryReceiptRule item : items) {
            WeightedReceiptRule derived = WeightedReceiptRules.newWeightedReceiptRule(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyWeightedReceiptRule(WeightedReceiptRule item) {
        return ReceiptVariancePolicies.normalizeReceiptVarianceCode(item.getCode());
    }
}
