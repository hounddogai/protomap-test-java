package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.spendctl.vendorspend.digest.BatchedVendorSpendOverridePolicies;
import com.acme.finance.spendctl.vendorspend.digest.VendorSpendBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalVendorSpendMilestoneFromBundleBridge {
    private RegionalVendorSpendMilestoneFromBundleBridge() {}

    public static Map<String, Double> summarizeVendorSpendBundlesForMilestone(List<VendorSpendBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalVendorSpendMilestone> deriveRegionalVendorSpendMilestonesFromBundle(List<VendorSpendBundle> items) {
        List<RegionalVendorSpendMilestone> out = new ArrayList<>();
        for (VendorSpendBundle item : items) {
            RegionalVendorSpendMilestone derived = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planRegionalVendorSpendMilestone(RegionalVendorSpendMilestone item) {
        return BatchedVendorSpendOverridePolicies.batchedVendorSpendOverrideBucket(item.effectiveVolume());
    }
}
