package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureExceptionReports {
    private ExposureExceptionReports() {}

    public static ExposureExceptionReport buildExposureExceptionReport(String title, List<ExposureException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposureException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposureExceptionReport(title, totals, counts, clock.now());
    }
}
