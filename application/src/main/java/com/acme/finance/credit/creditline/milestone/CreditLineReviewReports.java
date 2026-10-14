package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineReviewReports {
    private CreditLineReviewReports() {}

    public static CreditLineReviewReport buildCreditLineReviewReport(String title, List<CreditLineReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CreditLineReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CreditLineReviewReport(title, totals, counts, clock.now());
    }
}
