package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedValidationThresholdReports {
    private BatchedValidationThresholdReports() {}

    public static BatchedValidationThresholdReport buildBatchedValidationThresholdReport(String title, List<BatchedValidationThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedValidationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedValidationThresholdReport(title, totals, counts, clock.now());
    }
}
