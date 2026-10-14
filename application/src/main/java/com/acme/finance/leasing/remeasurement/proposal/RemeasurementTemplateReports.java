package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementTemplateReports {
    private RemeasurementTemplateReports() {}

    public static RemeasurementTemplateReport buildRemeasurementTemplateReport(String title, List<RemeasurementTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementTemplate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementTemplateReport(title, totals, counts, clock.now());
    }
}
