package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalCapitalCallReservationReports {
    private GlobalCapitalCallReservationReports() {}

    public static GlobalCapitalCallReservationReport buildGlobalCapitalCallReservationReport(String title, List<GlobalCapitalCallReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalCapitalCallReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalCapitalCallReservationReport(title, totals, counts, clock.now());
    }
}
