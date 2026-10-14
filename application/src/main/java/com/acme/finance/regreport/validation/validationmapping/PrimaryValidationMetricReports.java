package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryValidationMetricReports {
    private PrimaryValidationMetricReports() {}

    public static PrimaryValidationMetricReport buildPrimaryValidationMetricReport(String title, List<PrimaryValidationMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryValidationMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryValidationMetricReport(title, totals, counts, clock.now());
    }
}
