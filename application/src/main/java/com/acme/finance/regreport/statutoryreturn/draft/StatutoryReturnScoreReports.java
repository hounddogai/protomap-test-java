package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnScoreReports {
    private StatutoryReturnScoreReports() {}

    public static StatutoryReturnScoreReport buildStatutoryReturnScoreReport(String title, List<StatutoryReturnScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StatutoryReturnScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StatutoryReturnScoreReport(title, totals, counts, clock.now());
    }
}
