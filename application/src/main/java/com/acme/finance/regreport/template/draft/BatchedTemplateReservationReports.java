package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedTemplateReservationReports {
    private BatchedTemplateReservationReports() {}

    public static BatchedTemplateReservationReport buildBatchedTemplateReservationReport(String title, List<BatchedTemplateReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedTemplateReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedTemplateReservationReport(title, totals, counts, clock.now());
    }
}
