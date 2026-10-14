package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackVendorSpendSegmentReports {
    private FallbackVendorSpendSegmentReports() {}

    public static FallbackVendorSpendSegmentReport buildFallbackVendorSpendSegmentReport(String title, List<FallbackVendorSpendSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (FallbackVendorSpendSegment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new FallbackVendorSpendSegmentReport(title, totals, counts, clock.now());
    }
}
