package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationScheduleReports {
    private ReconciliationScheduleReports() {}

    public static ReconciliationScheduleReport buildReconciliationScheduleReport(String title, List<ReconciliationSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReconciliationSchedule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReconciliationScheduleReport(title, totals, counts, clock.now());
    }
}
