package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalVendorSpendReservationReports {
    private RegionalVendorSpendReservationReports() {}

    public static RegionalVendorSpendReservationReport buildRegionalVendorSpendReservationReport(String title, List<RegionalVendorSpendReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (RegionalVendorSpendReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new RegionalVendorSpendReservationReport(title, totals, counts, clock.now());
    }
}
