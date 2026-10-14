package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendBundleReports {
    private VendorSpendBundleReports() {}

    public static VendorSpendBundleReport buildVendorSpendBundleReport(String title, List<VendorSpendBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VendorSpendBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VendorSpendBundleReport(title, totals, counts, clock.now());
    }
}
