package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverRecordReports {
    private DriverRecordReports() {}

    public static DriverRecordReport buildDriverRecordReport(String title, List<DriverRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DriverRecord item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DriverRecordReport(title, totals, counts, clock.now());
    }
}
