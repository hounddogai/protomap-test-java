package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalDigestReports {
    private JournalDigestReports() {}

    public static JournalDigestReport buildJournalDigestReport(String title, List<JournalDigest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalDigest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalDigestReport(title, totals, counts, clock.now());
    }
}
