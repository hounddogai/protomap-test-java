package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingReceiptAllocationReports {
    private PendingReceiptAllocationReports() {}

    public static PendingReceiptAllocationReport buildPendingReceiptAllocationReport(String title, List<PendingReceiptAllocation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingReceiptAllocation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingReceiptAllocationReport(title, totals, counts, clock.now());
    }
}
