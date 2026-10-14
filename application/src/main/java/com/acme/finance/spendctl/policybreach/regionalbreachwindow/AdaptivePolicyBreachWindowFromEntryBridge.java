package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.spendctl.receipt.bundle.ReceiptEntry;
import com.acme.finance.spendctl.receipt.bundle.ReceiptEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptivePolicyBreachWindowFromEntryBridge {
    private AdaptivePolicyBreachWindowFromEntryBridge() {}

    public static Map<String, Double> summarizeReceiptEntriesForWindow(List<ReceiptEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptivePolicyBreachWindow> deriveAdaptivePolicyBreachWindowsFromEntry(List<ReceiptEntry> items) {
        List<AdaptivePolicyBreachWindow> out = new ArrayList<>();
        for (ReceiptEntry item : items) {
            AdaptivePolicyBreachWindow derived = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectAdaptivePolicyBreachWindow(AdaptivePolicyBreachWindow item) {
        return ReceiptEntryPolicies.receiptEntryBucket(item.adjustedVolume());
    }
}
