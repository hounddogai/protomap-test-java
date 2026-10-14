package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementNoticeReports {
    private RemeasurementNoticeReports() {}

    public static RemeasurementNoticeReport buildRemeasurementNoticeReport(String title, List<RemeasurementNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementNoticeReport(title, totals, counts, clock.now());
    }
}
