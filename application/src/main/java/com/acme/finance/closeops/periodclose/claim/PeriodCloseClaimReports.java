package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseClaimReports {
    private PeriodCloseClaimReports() {}

    public static PeriodCloseClaimReport buildPeriodCloseClaimReport(String title, List<PeriodCloseClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseClaimReport(title, totals, counts, clock.now());
    }
}
