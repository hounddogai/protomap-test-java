package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledTaxReturnRequestReports {
    private ScheduledTaxReturnRequestReports() {}

    public static ScheduledTaxReturnRequestReport buildScheduledTaxReturnRequestReport(String title, List<ScheduledTaxReturnRequest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledTaxReturnRequest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledTaxReturnRequestReport(title, totals, counts, clock.now());
    }
}
