package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCapitalCallReviewReports {
    private BatchedCapitalCallReviewReports() {}

    public static BatchedCapitalCallReviewReport buildBatchedCapitalCallReviewReport(String title, List<BatchedCapitalCallReview> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedCapitalCallReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedCapitalCallReviewReport(title, totals, counts, clock.now());
    }
}
