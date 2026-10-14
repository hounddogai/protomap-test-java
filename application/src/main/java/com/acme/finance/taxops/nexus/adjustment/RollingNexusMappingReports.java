package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingNexusMappingReports {
    private RollingNexusMappingReports() {}

    public static RollingNexusMappingReport buildRollingNexusMappingReport(String title, List<RollingNexusMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingNexusMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingNexusMappingReport(title, totals, counts, clock.now());
    }
}
