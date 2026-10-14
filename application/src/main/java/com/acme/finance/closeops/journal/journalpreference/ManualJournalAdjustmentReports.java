package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualJournalAdjustmentReports {
    private ManualJournalAdjustmentReports() {}

    public static ManualJournalAdjustmentReport buildManualJournalAdjustmentReport(String title, List<ManualJournalAdjustment> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ManualJournalAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ManualJournalAdjustmentReport(title, totals, counts, clock.now());
    }
}
