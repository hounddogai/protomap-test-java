package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedExposureBundleReports {
    private BatchedExposureBundleReports() {}

    public static BatchedExposureBundleReport buildBatchedExposureBundleReport(String title, List<BatchedExposureBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedExposureBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedExposureBundleReport(title, totals, counts, clock.now());
    }
}
