package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedRemeasurementScheduleReports {
    private CappedRemeasurementScheduleReports() {}

    public static CappedRemeasurementScheduleReport buildCappedRemeasurementScheduleReport(String title, List<CappedRemeasurementSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedRemeasurementSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedRemeasurementScheduleReport(title, totals, counts, clock.now());
    }
}
