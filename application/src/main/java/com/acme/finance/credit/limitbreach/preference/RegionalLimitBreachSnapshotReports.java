package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalLimitBreachSnapshotReports {
    private RegionalLimitBreachSnapshotReports() {}

    public static RegionalLimitBreachSnapshotReport buildRegionalLimitBreachSnapshotReport(String title, List<RegionalLimitBreachSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalLimitBreachSnapshot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalLimitBreachSnapshotReport(title, totals, counts, clock.now());
    }
}
