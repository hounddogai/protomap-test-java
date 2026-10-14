package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendNoticeReports {
    private VendorSpendNoticeReports() {}

    public static VendorSpendNoticeReport buildVendorSpendNoticeReport(String title, List<VendorSpendNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (VendorSpendNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new VendorSpendNoticeReport(title, totals, counts, clock.now());
    }
}
