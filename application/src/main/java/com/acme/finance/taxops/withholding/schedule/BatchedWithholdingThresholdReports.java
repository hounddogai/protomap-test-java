package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedWithholdingThresholdReports {
    private BatchedWithholdingThresholdReports() {}

    public static BatchedWithholdingThresholdReport buildBatchedWithholdingThresholdReport(String title, List<BatchedWithholdingThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedWithholdingThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedWithholdingThresholdReport(title, totals, counts, clock.now());
    }
}
