package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AllocationCheckpointReports {
    private AllocationCheckpointReports() {}

    public static AllocationCheckpointReport buildAllocationCheckpointReport(String title, List<AllocationCheckpoint> items, Clock clock) {
        Map<String, List<AllocationCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AllocationCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AllocationCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AllocationCheckpointReport(title, totals, counts, clock.now());
    }
}
