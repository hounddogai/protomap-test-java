package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalBatchReports {
    private JournalBatchReports() {}

    public static JournalBatchReport buildJournalBatchReport(String title, List<JournalBatch> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalBatchReport(title, totals, counts, clock.now());
    }
}
