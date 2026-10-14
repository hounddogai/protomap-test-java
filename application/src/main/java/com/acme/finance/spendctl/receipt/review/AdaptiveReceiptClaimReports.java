package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveReceiptClaimReports {
    private AdaptiveReceiptClaimReports() {}

    public static AdaptiveReceiptClaimReport buildAdaptiveReceiptClaimReport(String title, List<AdaptiveReceiptClaim> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AdaptiveReceiptClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AdaptiveReceiptClaimReport(title, totals, counts, clock.now());
    }
}
