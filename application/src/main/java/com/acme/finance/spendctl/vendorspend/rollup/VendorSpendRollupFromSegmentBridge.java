package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.spendctl.vendorspend.variance.VendorSpendSegment;
import com.acme.finance.spendctl.vendorspend.variance.VendorSpendSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendRollupFromSegmentBridge {
    private VendorSpendRollupFromSegmentBridge() {}

    public static Map<String, Double> summarizeVendorSpendSegmentsForRollup(List<VendorSpendSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendRollup> deriveVendorSpendRollupsFromSegment(List<VendorSpendSegment> items) {
        List<VendorSpendRollup> out = new ArrayList<>();
        for (VendorSpendSegment item : items) {
            VendorSpendRollup derived = VendorSpendRollups.newVendorSpendRollup(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planVendorSpendRollup(VendorSpendRollup item) {
        return VendorSpendSegmentPolicies.vendorSpendSegmentBucket(item.effectiveValue());
    }
}
