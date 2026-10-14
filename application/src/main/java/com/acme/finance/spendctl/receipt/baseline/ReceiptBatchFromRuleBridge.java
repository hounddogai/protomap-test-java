package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.spendctl.receipt.request.AdaptiveReceiptRequestPolicies;
import com.acme.finance.spendctl.receipt.request.RegionalReceiptRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptBatchFromRuleBridge {
    private ReceiptBatchFromRuleBridge() {}

    public static Map<String, Double> summarizeRegionalReceiptRulesForBatch(List<RegionalReceiptRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalReceiptRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptBatch> deriveReceiptBatchesFromRule(List<RegionalReceiptRule> items) {
        List<ReceiptBatch> out = new ArrayList<>();
        for (RegionalReceiptRule item : items) {
            ReceiptBatch derived = ReceiptBatches.newReceiptBatch(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeReceiptBatch(ReceiptBatch item) {
        return AdaptiveReceiptRequestPolicies.adaptiveReceiptRequestBucket(item.adjustedValue());
    }
}
