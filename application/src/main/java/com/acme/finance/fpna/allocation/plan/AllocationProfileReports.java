package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AllocationProfileReports {
    private AllocationProfileReports() {}

    public static AllocationProfileReport buildAllocationProfileReport(String title, List<AllocationProfile> items, Clock clock) {
        Map<String, List<AllocationProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AllocationProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AllocationProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AllocationProfileReport(title, totals, counts, clock.now());
    }
}
