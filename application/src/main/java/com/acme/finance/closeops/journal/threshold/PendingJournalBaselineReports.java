package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingJournalBaselineReports {
    private PendingJournalBaselineReports() {}

    public static PendingJournalBaselineReport buildPendingJournalBaselineReport(String title, List<PendingJournalBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingJournalBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingJournalBaselineReport(title, totals, counts, clock.now());
    }
}
