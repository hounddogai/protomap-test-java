package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureRequestReports {
    private ExposureRequestReports() {}

    public static ExposureRequestReport buildExposureRequestReport(String title, List<ExposureRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposureRequest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposureRequestReport(title, totals, counts, clock.now());
    }
}
