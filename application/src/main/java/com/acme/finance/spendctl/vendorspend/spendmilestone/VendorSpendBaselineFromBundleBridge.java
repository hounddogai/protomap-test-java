package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.spendctl.purchasecard.adjustment.PurchaseCardSummaryPolicies;
import com.acme.finance.spendctl.purchasecard.adjustment.WeightedPurchaseCardBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendBaselineFromBundleBridge {
    private VendorSpendBaselineFromBundleBridge() {}

    public static Map<String, Double> summarizeWeightedPurchaseCardBundlesForBaseline(List<WeightedPurchaseCardBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedPurchaseCardBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendBaseline> deriveVendorSpendBaselinesFromBundle(List<WeightedPurchaseCardBundle> items) {
        List<VendorSpendBaseline> out = new ArrayList<>();
        for (WeightedPurchaseCardBundle item : items) {
            VendorSpendBaseline derived = VendorSpendBaselines.newVendorSpendBaseline(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveVendorSpendBaseline(VendorSpendBaseline item) {
        return PurchaseCardSummaryPolicies.purchaseCardSummaryBucket(item.netTotal());
    }
}
