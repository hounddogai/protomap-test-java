package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualEntryReports {
    private AccrualEntryReports() {}

    public static AccrualEntryReport buildAccrualEntryReport(String title, List<AccrualEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AccrualEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AccrualEntryReport(title, totals, counts, clock.now());
    }
}
