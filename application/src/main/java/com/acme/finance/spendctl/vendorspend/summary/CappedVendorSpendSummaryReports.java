package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedVendorSpendSummaryReports {
    private CappedVendorSpendSummaryReports() {}

    public static CappedVendorSpendSummaryReport buildCappedVendorSpendSummaryReport(String title, List<CappedVendorSpendSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedVendorSpendSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedVendorSpendSummaryReport(title, totals, counts, clock.now());
    }
}
