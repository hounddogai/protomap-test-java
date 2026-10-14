package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.spendctl.receipt.notice.AdaptiveReceiptNoticePolicies;
import com.acme.finance.spendctl.receipt.notice.PrimaryReceiptRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedPolicyBreachOverrideFromRuleBridge {
    private BatchedPolicyBreachOverrideFromRuleBridge() {}

    public static Map<String, Double> summarizePrimaryReceiptRulesForOverride(List<PrimaryReceiptRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryReceiptRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedPolicyBreachOverride> deriveBatchedPolicyBreachOverridesFromRule(List<PrimaryReceiptRule> items) {
        List<BatchedPolicyBreachOverride> out = new ArrayList<>();
        for (PrimaryReceiptRule item : items) {
            BatchedPolicyBreachOverride derived = BatchedPolicyBreachOverrides.newBatchedPolicyBreachOverride(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchBatchedPolicyBreachOverride(BatchedPolicyBreachOverride item) {
        return AdaptiveReceiptNoticePolicies.adaptiveReceiptNoticeBucket(item.projectedLoad());
    }
}
