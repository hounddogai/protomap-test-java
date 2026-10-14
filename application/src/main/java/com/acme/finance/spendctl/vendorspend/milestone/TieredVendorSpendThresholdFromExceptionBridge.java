package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.spendctl.purchasecard.tier.PurchaseCardCyclePolicies;
import com.acme.finance.spendctl.purchasecard.tier.PurchaseCardException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredVendorSpendThresholdFromExceptionBridge {
    private TieredVendorSpendThresholdFromExceptionBridge() {}

    public static Map<String, Double> summarizePurchaseCardExceptionsForThreshold(List<PurchaseCardException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TieredVendorSpendThreshold> deriveTieredVendorSpendThresholdsFromException(List<PurchaseCardException> items) {
        List<TieredVendorSpendThreshold> out = new ArrayList<>();
        for (PurchaseCardException item : items) {
            TieredVendorSpendThreshold derived = TieredVendorSpendThresholds.newTieredVendorSpendThreshold(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceTieredVendorSpendThreshold(TieredVendorSpendThreshold item) {
        return PurchaseCardCyclePolicies.normalizePurchaseCardCycleCode(item.getCode());
    }
}
