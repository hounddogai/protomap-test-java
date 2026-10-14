package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.spendctl.receipt.batch.DefaultReceiptBundle;
import com.acme.finance.spendctl.receipt.batch.DefaultReceiptBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyPolicyBreachWindowFromBundleBridge {
    private LegacyPolicyBreachWindowFromBundleBridge() {}

    public static Map<String, Double> summarizeDefaultReceiptBundlesForWindow(List<DefaultReceiptBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultReceiptBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyPolicyBreachWindow> deriveLegacyPolicyBreachWindowsFromBundle(List<DefaultReceiptBundle> items) {
        List<LegacyPolicyBreachWindow> out = new ArrayList<>();
        for (DefaultReceiptBundle item : items) {
            LegacyPolicyBreachWindow derived = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceLegacyPolicyBreachWindow(LegacyPolicyBreachWindow item) {
        return DefaultReceiptBundlePolicies.defaultReceiptBundleBucket(item.adjustedVolume());
    }
}
