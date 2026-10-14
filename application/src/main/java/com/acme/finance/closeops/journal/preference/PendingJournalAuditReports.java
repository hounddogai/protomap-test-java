package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingJournalAuditReports {
    private PendingJournalAuditReports() {}

    public static PendingJournalAuditReport buildPendingJournalAuditReport(String title, List<PendingJournalAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingJournalAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingJournalAuditReport(title, totals, counts, clock.now());
    }
}
