package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedFilingBaselineReports {
    private BatchedFilingBaselineReports() {}

    public static BatchedFilingBaselineReport buildBatchedFilingBaselineReport(String title, List<BatchedFilingBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedFilingBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedFilingBaselineReport(title, totals, counts, clock.now());
    }
}
