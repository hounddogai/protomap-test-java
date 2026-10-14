package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.spendctl.receipt.preference.ReceiptReview;
import com.acme.finance.spendctl.receipt.preference.ReceiptTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendBundleFromReviewBridge {
    private VendorSpendBundleFromReviewBridge() {}

    public static Map<String, Double> summarizeReceiptReviewsForBundle(List<ReceiptReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendBundle> deriveVendorSpendBundlesFromReview(List<ReceiptReview> items) {
        List<VendorSpendBundle> out = new ArrayList<>();
        for (ReceiptReview item : items) {
            VendorSpendBundle derived = VendorSpendBundles.newVendorSpendBundle(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceVendorSpendBundle(VendorSpendBundle item) {
        return ReceiptTemplatePolicies.classifyReceiptTemplate(item.effectiveExposure());
    }
}
