package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalReceiptReservationReports {
    private GlobalReceiptReservationReports() {}

    public static GlobalReceiptReservationReport buildGlobalReceiptReservationReport(String title, List<GlobalReceiptReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalReceiptReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalReceiptReservationReport(title, totals, counts, clock.now());
    }
}
