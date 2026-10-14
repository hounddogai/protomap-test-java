package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedLeaseNoticeReports {
    private BatchedLeaseNoticeReports() {}

    public static BatchedLeaseNoticeReport buildBatchedLeaseNoticeReport(String title, List<BatchedLeaseNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedLeaseNotice item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.projectedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedLeaseNoticeReport(title, totals, counts, clock.now());
    }
}
