package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureThresholdReports {
    private ExposureThresholdReports() {}

    public static ExposureThresholdReport buildExposureThresholdReport(String title, List<ExposureThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposureThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposureThresholdReport(title, totals, counts, clock.now());
    }
}
