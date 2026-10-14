package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedJournalAuditReports {
    private WeightedJournalAuditReports() {}

    public static WeightedJournalAuditReport buildWeightedJournalAuditReport(String title, List<WeightedJournalAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedJournalAudit item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedJournalAuditReport(title, totals, counts, clock.now());
    }
}
