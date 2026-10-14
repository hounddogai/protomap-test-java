package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.spendctl.vendorspend.milestone.TieredVendorSpendThreshold;
import com.acme.finance.spendctl.vendorspend.milestone.TieredVendorSpendThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendMappingFromThresholdBridge {
    private VendorSpendMappingFromThresholdBridge() {}

    public static Map<String, Double> summarizeTieredVendorSpendThresholdsForMapping(List<TieredVendorSpendThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredVendorSpendThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendMapping> deriveVendorSpendMappingsFromThreshold(List<TieredVendorSpendThreshold> items) {
        List<VendorSpendMapping> out = new ArrayList<>();
        for (TieredVendorSpendThreshold item : items) {
            VendorSpendMapping derived = VendorSpendMappings.newVendorSpendMapping(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeVendorSpendMapping(VendorSpendMapping item) {
        return TieredVendorSpendThresholdPolicies.classifyTieredVendorSpendThreshold(item.weightedVolume());
    }
}
