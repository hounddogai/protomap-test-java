package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedFilingEstimateReports {
    private BatchedFilingEstimateReports() {}

    public static BatchedFilingEstimateReport buildBatchedFilingEstimateReport(String title, List<BatchedFilingEstimate> items, Clock clock) {
        Map<String, List<BatchedFilingEstimate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedFilingEstimate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedFilingEstimate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedFilingEstimateReport(title, totals, counts, clock.now());
    }
}
