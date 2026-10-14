package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedRatingBatchReports {
    private BatchedRatingBatchReports() {}

    public static BatchedRatingBatchReport buildBatchedRatingBatchReport(String title, List<BatchedRatingBatch> items, Clock clock) {
        Map<String, List<BatchedRatingBatch>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedRatingBatch>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedRatingBatch> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedRatingBatchReport(title, totals, counts, clock.now());
    }
}
