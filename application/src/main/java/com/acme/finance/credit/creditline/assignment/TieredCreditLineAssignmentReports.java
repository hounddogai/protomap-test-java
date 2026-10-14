package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCreditLineAssignmentReports {
    private TieredCreditLineAssignmentReports() {}

    public static TieredCreditLineAssignmentReport buildTieredCreditLineAssignmentReport(String title, List<TieredCreditLineAssignment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredCreditLineAssignment item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredCreditLineAssignmentReport(title, totals, counts, clock.now());
    }
}
