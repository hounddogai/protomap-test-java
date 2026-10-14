package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AllocationSnapshotReports {
    private AllocationSnapshotReports() {}

    public static AllocationSnapshotReport buildAllocationSnapshotReport(String title, List<AllocationSnapshot> items, Clock clock) {
        Map<String, List<AllocationSnapshot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AllocationSnapshot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AllocationSnapshot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AllocationSnapshotReport(title, totals, counts, clock.now());
    }
}
