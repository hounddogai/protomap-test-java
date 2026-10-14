package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedBankStatementMetricReports {
    private BatchedBankStatementMetricReports() {}

    public static BatchedBankStatementMetricReport buildBatchedBankStatementMetricReport(String title, List<BatchedBankStatementMetric> items, Clock clock) {
        Map<String, List<BatchedBankStatementMetric>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedBankStatementMetric>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedBankStatementMetric> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedBankStatementMetricReport(title, totals, counts, clock.now());
    }
}
