package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AllocationBatchReports {
    private AllocationBatchReports() {}

    public static AllocationBatchReport buildAllocationBatchReport(String title, List<AllocationBatch> items, Clock clock) {
        Map<String, List<AllocationBatch>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AllocationBatch>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AllocationBatch> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AllocationBatchReport(title, totals, counts, clock.now());
    }
}
