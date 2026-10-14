package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementDraftReports {
    private RemeasurementDraftReports() {}

    public static RemeasurementDraftReport buildRemeasurementDraftReport(String title, List<RemeasurementDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RemeasurementDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RemeasurementDraftReport(title, totals, counts, clock.now());
    }
}
