package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionReviewReports {
    private CashPositionReviewReports() {}

    public static CashPositionReviewReport buildCashPositionReviewReport(String title, List<CashPositionReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (CashPositionReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new CashPositionReviewReport(title, totals, counts, clock.now());
    }
}
