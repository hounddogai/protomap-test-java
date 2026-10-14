package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalPreferenceReports {
    private JournalPreferenceReports() {}

    public static JournalPreferenceReport buildJournalPreferenceReport(String title, List<JournalPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalPreferenceReport(title, totals, counts, clock.now());
    }
}
