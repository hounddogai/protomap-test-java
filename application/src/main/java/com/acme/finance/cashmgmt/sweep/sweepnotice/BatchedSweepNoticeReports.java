package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedSweepNoticeReports {
    private BatchedSweepNoticeReports() {}

    public static BatchedSweepNoticeReport buildBatchedSweepNoticeReport(String title, List<BatchedSweepNotice> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedSweepNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedSweepNoticeReport(title, totals, counts, clock.now());
    }
}
