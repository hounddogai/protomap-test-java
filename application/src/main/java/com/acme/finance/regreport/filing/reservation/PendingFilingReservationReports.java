package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingFilingReservationReports {
    private PendingFilingReservationReports() {}

    public static PendingFilingReservationReport buildPendingFilingReservationReport(String title, List<PendingFilingReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingFilingReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingFilingReservationReport(title, totals, counts, clock.now());
    }
}
