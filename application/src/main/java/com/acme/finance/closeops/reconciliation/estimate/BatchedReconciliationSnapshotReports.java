package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BatchedReconciliationSnapshotReports {
    private BatchedReconciliationSnapshotReports() {}

    public static BatchedReconciliationSnapshotReport buildBatchedReconciliationSnapshotReport(String title, List<BatchedReconciliationSnapshot> items, Clock clock) {
        Map<String, List<BatchedReconciliationSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BatchedReconciliationSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BatchedReconciliationSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BatchedReconciliationSnapshotReport(title, totals, counts, clock.now());
    }
}
