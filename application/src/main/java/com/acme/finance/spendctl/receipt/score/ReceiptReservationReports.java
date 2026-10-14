package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptReservationReports {
    private ReceiptReservationReports() {}

    public static ReceiptReservationReport buildReceiptReservationReport(String title, List<ReceiptReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReceiptReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReceiptReservationReport(title, totals, counts, clock.now());
    }
}
