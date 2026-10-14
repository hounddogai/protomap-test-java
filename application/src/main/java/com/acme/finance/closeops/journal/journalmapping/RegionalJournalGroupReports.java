package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalJournalGroupReports {
    private RegionalJournalGroupReports() {}

    public static RegionalJournalGroupReport buildRegionalJournalGroupReport(String title, List<RegionalJournalGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalJournalGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalJournalGroupReport(title, totals, counts, clock.now());
    }
}
