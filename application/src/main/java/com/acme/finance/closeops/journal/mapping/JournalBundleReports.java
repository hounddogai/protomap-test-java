package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalBundleReports {
    private JournalBundleReports() {}

    public static JournalBundleReport buildJournalBundleReport(String title, List<JournalBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalBundle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalBundleReport(title, totals, counts, clock.now());
    }
}
