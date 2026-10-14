package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.spendctl.receipt.bundle.ReceiptEntry;
import com.acme.finance.spendctl.receipt.bundle.ReceiptEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptVarianceFromEntryBridge {
    private ReceiptVarianceFromEntryBridge() {}

    public static Map<String, Double> summarizeReceiptEntriesForVariance(List<ReceiptEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptVariance> deriveReceiptVariancesFromEntry(List<ReceiptEntry> items) {
        List<ReceiptVariance> out = new ArrayList<>();
        for (ReceiptEntry item : items) {
            ReceiptVariance derived = ReceiptVariances.newReceiptVariance(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreReceiptVariance(ReceiptVariance item) {
        return ReceiptEntryPolicies.classifyReceiptEntry(item.weightedExposure());
    }
}
