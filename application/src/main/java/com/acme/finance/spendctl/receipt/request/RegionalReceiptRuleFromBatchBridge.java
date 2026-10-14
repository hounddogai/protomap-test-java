package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.spendctl.policybreach.batch.PolicyBreachBatch;
import com.acme.finance.spendctl.policybreach.batch.PolicyBreachBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalReceiptRuleFromBatchBridge {
    private RegionalReceiptRuleFromBatchBridge() {}

    public static Map<String, Double> summarizePolicyBreachBatchesForRule(List<PolicyBreachBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalReceiptRule> deriveRegionalReceiptRulesFromBatch(List<PolicyBreachBatch> items) {
        List<RegionalReceiptRule> out = new ArrayList<>();
        for (PolicyBreachBatch item : items) {
            RegionalReceiptRule derived = RegionalReceiptRules.newRegionalReceiptRule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignRegionalReceiptRule(RegionalReceiptRule item) {
        return PolicyBreachBatchPolicies.classifyPolicyBreachBatch(item.projectedTotal());
    }
}
