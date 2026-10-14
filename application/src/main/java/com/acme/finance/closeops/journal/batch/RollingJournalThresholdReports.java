package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingJournalThresholdReports {
    private RollingJournalThresholdReports() {}

    public static RollingJournalThresholdReport buildRollingJournalThresholdReport(String title, List<RollingJournalThreshold> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RollingJournalThreshold item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RollingJournalThresholdReport(title, totals, counts, clock.now());
    }
}
