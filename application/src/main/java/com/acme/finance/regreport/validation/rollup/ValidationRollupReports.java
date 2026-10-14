package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationRollupReports {
    private ValidationRollupReports() {}

    public static ValidationRollupReport buildValidationRollupReport(String title, List<ValidationRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ValidationRollup item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ValidationRollupReport(title, totals, counts, clock.now());
    }
}
