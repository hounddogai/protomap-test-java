package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedValidationThresholdReports {
    private CappedValidationThresholdReports() {}

    public static CappedValidationThresholdReport buildCappedValidationThresholdReport(String title, List<CappedValidationThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CappedValidationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CappedValidationThresholdReport(title, totals, counts, clock.now());
    }
}
