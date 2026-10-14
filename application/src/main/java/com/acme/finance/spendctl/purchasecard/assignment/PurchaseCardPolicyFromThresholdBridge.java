package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.spendctl.vendorspend.milestone.ManualVendorSpendThreshold;
import com.acme.finance.spendctl.vendorspend.milestone.ManualVendorSpendThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardPolicyFromThresholdBridge {
    private PurchaseCardPolicyFromThresholdBridge() {}

    public static Map<String, Double> summarizeManualVendorSpendThresholdsForPolicy(List<ManualVendorSpendThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualVendorSpendThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardPolicy> derivePurchaseCardPoliciesFromThreshold(List<ManualVendorSpendThreshold> items) {
        List<PurchaseCardPolicy> out = new ArrayList<>();
        for (ManualVendorSpendThreshold item : items) {
            PurchaseCardPolicy derived = PurchaseCardPolicies.newPurchaseCardPolicy(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settlePurchaseCardPolicy(PurchaseCardPolicy item) {
        return ManualVendorSpendThresholdPolicies.manualVendorSpendThresholdWeight(5, true);
    }
}
