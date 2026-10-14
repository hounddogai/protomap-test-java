package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalJournalScheduleReports {
    private SeasonalJournalScheduleReports() {}

    public static SeasonalJournalScheduleReport buildSeasonalJournalScheduleReport(String title, List<SeasonalJournalSchedule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalJournalSchedule item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalJournalScheduleReport(title, totals, counts, clock.now());
    }
}
