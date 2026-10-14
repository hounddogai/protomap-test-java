package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveJournalAuditReports {
    private AdaptiveJournalAuditReports() {}

    public static AdaptiveJournalAuditReport buildAdaptiveJournalAuditReport(String title, List<AdaptiveJournalAudit> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveJournalAudit item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveJournalAuditReport(title, totals, counts, clock.now());
    }
}
