package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposurePolicyReports {
    private ExposurePolicyReports() {}

    public static ExposurePolicyReport buildExposurePolicyReport(String title, List<ExposurePolicy> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ExposurePolicy item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ExposurePolicyReport(title, totals, counts, clock.now());
    }
}
