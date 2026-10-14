package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledValidationMappingReports {
    private ScheduledValidationMappingReports() {}

    public static ScheduledValidationMappingReport buildScheduledValidationMappingReport(String title, List<ScheduledValidationMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledValidationMapping item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledValidationMappingReport(title, totals, counts, clock.now());
    }
}
