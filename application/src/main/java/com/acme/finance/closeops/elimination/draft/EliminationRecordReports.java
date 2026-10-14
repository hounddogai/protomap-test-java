package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationRecordReports {
    private EliminationRecordReports() {}

    public static EliminationRecordReport buildEliminationRecordReport(String title, List<EliminationRecord> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (EliminationRecord item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new EliminationRecordReport(title, totals, counts, clock.now());
    }
}
