package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptEntryReports {
    private ReceiptEntryReports() {}

    public static ReceiptEntryReport buildReceiptEntryReport(String title, List<ReceiptEntry> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReceiptEntry item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReceiptEntryReport(title, totals, counts, clock.now());
    }
}
