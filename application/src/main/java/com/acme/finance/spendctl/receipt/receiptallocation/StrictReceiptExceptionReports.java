package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictReceiptExceptionReports {
    private StrictReceiptExceptionReports() {}

    public static StrictReceiptExceptionReport buildStrictReceiptExceptionReport(String title, List<StrictReceiptException> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictReceiptException item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictReceiptExceptionReport(title, totals, counts, clock.now());
    }
}
