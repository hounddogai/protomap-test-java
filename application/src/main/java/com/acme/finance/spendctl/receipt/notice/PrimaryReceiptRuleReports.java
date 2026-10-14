package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryReceiptRuleReports {
    private PrimaryReceiptRuleReports() {}

    public static PrimaryReceiptRuleReport buildPrimaryReceiptRuleReport(String title, List<PrimaryReceiptRule> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryReceiptRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryReceiptRuleReport(title, totals, counts, clock.now());
    }
}
