package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingWithholdingBaselineReports {
    private PendingWithholdingBaselineReports() {}

    public static PendingWithholdingBaselineReport buildPendingWithholdingBaselineReport(String title, List<PendingWithholdingBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingWithholdingBaseline item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingWithholdingBaselineReport(title, totals, counts, clock.now());
    }
}
