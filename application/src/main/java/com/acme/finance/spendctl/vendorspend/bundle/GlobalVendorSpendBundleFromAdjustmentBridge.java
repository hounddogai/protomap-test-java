package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.spendctl.policybreach.adjustment.CappedPolicyBreachMetricPolicies;
import com.acme.finance.spendctl.policybreach.adjustment.ManualPolicyBreachAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalVendorSpendBundleFromAdjustmentBridge {
    private GlobalVendorSpendBundleFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeManualPolicyBreachAdjustmentsForBundle(List<ManualPolicyBreachAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualPolicyBreachAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalVendorSpendBundle> deriveGlobalVendorSpendBundlesFromAdjustment(List<ManualPolicyBreachAdjustment> items) {
        List<GlobalVendorSpendBundle> out = new ArrayList<>();
        for (ManualPolicyBreachAdjustment item : items) {
            GlobalVendorSpendBundle derived = GlobalVendorSpendBundles.newGlobalVendorSpendBundle(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectGlobalVendorSpendBundle(GlobalVendorSpendBundle item) {
        return CappedPolicyBreachMetricPolicies.cappedPolicyBreachMetricWeight(4, true);
    }
}
