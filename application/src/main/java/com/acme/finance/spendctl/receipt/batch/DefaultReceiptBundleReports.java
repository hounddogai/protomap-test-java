package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultReceiptBundleReports {
    private DefaultReceiptBundleReports() {}

    public static DefaultReceiptBundleReport buildDefaultReceiptBundleReport(String title, List<DefaultReceiptBundle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultReceiptBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultReceiptBundleReport(title, totals, counts, clock.now());
    }
}
