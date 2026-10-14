package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalRenewalReservationReports {
    private GlobalRenewalReservationReports() {}

    public static GlobalRenewalReservationReport buildGlobalRenewalReservationReport(String title, List<GlobalRenewalReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalRenewalReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalRenewalReservationReport(title, totals, counts, clock.now());
    }
}
