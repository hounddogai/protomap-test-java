package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.spendctl.receipt.bundle.ReceiptEntryPolicies;
import com.acme.finance.spendctl.receipt.bundle.ReceiptMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardGroupFromMetricBridge {
    private PurchaseCardGroupFromMetricBridge() {}

    public static Map<String, Double> summarizeReceiptMetricsForGroup(List<ReceiptMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardGroup> derivePurchaseCardGroupsFromMetric(List<ReceiptMetric> items) {
        List<PurchaseCardGroup> out = new ArrayList<>();
        for (ReceiptMetric item : items) {
            PurchaseCardGroup derived = PurchaseCardGroups.newPurchaseCardGroup(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scorePurchaseCardGroup(PurchaseCardGroup item) {
        return ReceiptEntryPolicies.classifyReceiptEntry(item.effectiveExposure());
    }
}
