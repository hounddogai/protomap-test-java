package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalReservationReports {
    private JournalReservationReports() {}

    public static JournalReservationReport buildJournalReservationReport(String title, List<JournalReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (JournalReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new JournalReservationReport(title, totals, counts, clock.now());
    }
}
