package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptMappingReports {
    private ReceiptMappingReports() {}

    public static ReceiptMappingReport buildReceiptMappingReport(String title, List<ReceiptMapping> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ReceiptMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ReceiptMappingReport(title, totals, counts, clock.now());
    }
}
