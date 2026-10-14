package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptProfileReports {
    private ReceiptProfileReports() {}

    public static ReceiptProfileReport buildReceiptProfileReport(String title, List<ReceiptProfile> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReceiptProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReceiptProfileReport(title, totals, counts, clock.now());
    }
}
