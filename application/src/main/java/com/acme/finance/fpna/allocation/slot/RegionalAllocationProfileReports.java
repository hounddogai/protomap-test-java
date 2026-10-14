package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAllocationProfileReports {
    private RegionalAllocationProfileReports() {}

    public static RegionalAllocationProfileReport buildRegionalAllocationProfileReport(String title, List<RegionalAllocationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalAllocationProfile item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalAllocationProfileReport(title, totals, counts, clock.now());
    }
}
