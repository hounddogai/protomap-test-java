package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.spendctl.vendorspend.adjustment.VendorSpendAdjustmentPolicies;
import com.acme.finance.spendctl.vendorspend.adjustment.VendorSpendThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendLedgerFromThresholdBridge {
    private VendorSpendLedgerFromThresholdBridge() {}

    public static Map<String, Double> summarizeVendorSpendThresholdsForLedger(List<VendorSpendThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendLedger> deriveVendorSpendLedgersFromThreshold(List<VendorSpendThreshold> items) {
        List<VendorSpendLedger> out = new ArrayList<>();
        for (VendorSpendThreshold item : items) {
            VendorSpendLedger derived = VendorSpendLedgers.newVendorSpendLedger(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double computeVendorSpendLedger(VendorSpendLedger item) {
        return VendorSpendAdjustmentPolicies.vendorSpendAdjustmentWeight(5, true);
    }
}
