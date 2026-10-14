package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalRightOfUseMappingReports {
    private RegionalRightOfUseMappingReports() {}

    public static RegionalRightOfUseMappingReport buildRegionalRightOfUseMappingReport(String title, List<RegionalRightOfUseMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalRightOfUseMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalRightOfUseMappingReport(title, totals, counts, clock.now());
    }
}
