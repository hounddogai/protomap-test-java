package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingRemeasurementMappingReports {
    private RollingRemeasurementMappingReports() {}

    public static RollingRemeasurementMappingReport buildRollingRemeasurementMappingReport(String title, List<RollingRemeasurementMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingRemeasurementMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingRemeasurementMappingReport(title, totals, counts, clock.now());
    }
}
