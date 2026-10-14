package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.spendctl.vendorspend.window.VendorSpendTier;
import com.acme.finance.spendctl.vendorspend.window.VendorSpendWindowPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardDigestFromTierBridge {
    private PurchaseCardDigestFromTierBridge() {}

    public static Map<String, Double> summarizeVendorSpendTiersForDigest(List<VendorSpendTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardDigest> derivePurchaseCardDigestsFromTier(List<VendorSpendTier> items) {
        List<PurchaseCardDigest> out = new ArrayList<>();
        for (VendorSpendTier item : items) {
            PurchaseCardDigest derived = PurchaseCardDigests.newPurchaseCardDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyPurchaseCardDigest(PurchaseCardDigest item) {
        return VendorSpendWindowPolicies.classifyVendorSpendWindow(item.projectedTotal());
    }
}
