package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalEstimateReports {
    private JournalEstimateReports() {}

    public static JournalEstimateReport buildJournalEstimateReport(String title, List<JournalEstimate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalEstimate item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalEstimateReport(title, totals, counts, clock.now());
    }
}
