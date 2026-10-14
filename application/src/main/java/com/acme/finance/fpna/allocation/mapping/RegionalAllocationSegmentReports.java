package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAllocationSegmentReports {
    private RegionalAllocationSegmentReports() {}

    public static RegionalAllocationSegmentReport buildRegionalAllocationSegmentReport(String title, List<RegionalAllocationSegment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalAllocationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalAllocationSegmentReport(title, totals, counts, clock.now());
    }
}
