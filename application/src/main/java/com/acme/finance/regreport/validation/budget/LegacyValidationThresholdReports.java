package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyValidationThresholdReports {
    private LegacyValidationThresholdReports() {}

    public static LegacyValidationThresholdReport buildLegacyValidationThresholdReport(String title, List<LegacyValidationThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyValidationThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyValidationThresholdReport(title, totals, counts, clock.now());
    }
}
