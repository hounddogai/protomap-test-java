package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedFundMetricReports {
    private BatchedFundMetricReports() {}

    public static BatchedFundMetricReport buildBatchedFundMetricReport(String title, List<BatchedFundMetric> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedFundMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedFundMetricReport(title, totals, counts, clock.now());
    }
}
