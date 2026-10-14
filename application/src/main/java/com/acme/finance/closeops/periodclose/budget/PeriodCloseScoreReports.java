package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseScoreReports {
    private PeriodCloseScoreReports() {}

    public static PeriodCloseScoreReport buildPeriodCloseScoreReport(String title, List<PeriodCloseScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PeriodCloseScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PeriodCloseScoreReport(title, totals, counts, clock.now());
    }
}
