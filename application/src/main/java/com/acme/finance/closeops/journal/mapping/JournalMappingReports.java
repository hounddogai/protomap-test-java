package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalMappingReports {
    private JournalMappingReports() {}

    public static JournalMappingReport buildJournalMappingReport(String title, List<JournalMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalMappingReport(title, totals, counts, clock.now());
    }
}
