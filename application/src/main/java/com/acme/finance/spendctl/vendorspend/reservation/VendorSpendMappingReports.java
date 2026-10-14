package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendMappingReports {
    private VendorSpendMappingReports() {}

    public static VendorSpendMappingReport buildVendorSpendMappingReport(String title, List<VendorSpendMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VendorSpendMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VendorSpendMappingReport(title, totals, counts, clock.now());
    }
}
