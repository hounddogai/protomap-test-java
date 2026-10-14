package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationMilestoneReports {
    private ValidationMilestoneReports() {}

    public static ValidationMilestoneReport buildValidationMilestoneReport(String title, List<ValidationMilestone> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ValidationMilestone item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ValidationMilestoneReport(title, totals, counts, clock.now());
    }
}
