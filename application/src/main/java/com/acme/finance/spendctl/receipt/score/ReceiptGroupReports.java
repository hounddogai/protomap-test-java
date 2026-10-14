package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptGroupReports {
    private ReceiptGroupReports() {}

    public static ReceiptGroupReport buildReceiptGroupReport(String title, List<ReceiptGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReceiptGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReceiptGroupReport(title, totals, counts, clock.now());
    }
}
