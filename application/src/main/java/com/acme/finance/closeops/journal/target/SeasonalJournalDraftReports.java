package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalJournalDraftReports {
    private SeasonalJournalDraftReports() {}

    public static SeasonalJournalDraftReport buildSeasonalJournalDraftReport(String title, List<SeasonalJournalDraft> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalJournalDraft item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalJournalDraftReport(title, totals, counts, clock.now());
    }
}
