package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationSummaryReports {
    private ValidationSummaryReports() {}

    public static ValidationSummaryReport buildValidationSummaryReport(String title, List<ValidationSummary> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ValidationSummary item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ValidationSummaryReport(title, totals, counts, clock.now());
    }
}
