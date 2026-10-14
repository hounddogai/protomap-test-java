package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationProfileReports {
    private ValidationProfileReports() {}

    public static ValidationProfileReport buildValidationProfileReport(String title, List<ValidationProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ValidationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ValidationProfileReport(title, totals, counts, clock.now());
    }
}
