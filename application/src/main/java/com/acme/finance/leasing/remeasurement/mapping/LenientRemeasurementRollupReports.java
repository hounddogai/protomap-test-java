package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientRemeasurementRollupReports {
    private LenientRemeasurementRollupReports() {}

    public static LenientRemeasurementRollupReport buildLenientRemeasurementRollupReport(String title, List<LenientRemeasurementRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LenientRemeasurementRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LenientRemeasurementRollupReport(title, totals, counts, clock.now());
    }
}
