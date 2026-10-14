package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalMetricReports {
    private JournalMetricReports() {}

    public static JournalMetricReport buildJournalMetricReport(String title, List<JournalMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalMetric item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalMetricReport(title, totals, counts, clock.now());
    }
}
