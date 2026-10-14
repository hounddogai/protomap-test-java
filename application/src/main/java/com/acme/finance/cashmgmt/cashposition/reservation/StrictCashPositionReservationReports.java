package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictCashPositionReservationReports {
    private StrictCashPositionReservationReports() {}

    public static StrictCashPositionReservationReport buildStrictCashPositionReservationReport(String title, List<StrictCashPositionReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictCashPositionReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictCashPositionReservationReport(title, totals, counts, clock.now());
    }
}
