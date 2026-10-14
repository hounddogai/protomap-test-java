package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledExposureBundleReports {
    private ScheduledExposureBundleReports() {}

    public static ScheduledExposureBundleReport buildScheduledExposureBundleReport(String title, List<ScheduledExposureBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledExposureBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledExposureBundleReport(title, totals, counts, clock.now());
    }
}
